package com.payroll.dao;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.payroll.config.MongoDBConfig;
import com.payroll.model.Payroll;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class PayrollDAO {
    private static final String COLLECTION_NAME = "payrolls";
    private MongoCollection<Document> collection;

    public PayrollDAO() {
        this.collection = MongoDBConfig.getDatabase().getCollection(COLLECTION_NAME);
    }

    public boolean addPayroll(Payroll payroll) {
        try {
            Document doc = new Document()
                    .append("employeeId", payroll.getEmployeeId())
                    .append("payrollMonth", payroll.getPayrollMonth().toString())
                    .append("baseSalary", payroll.getBaseSalary())
                    .append("hoursWorked", payroll.getHoursWorked())
                    .append("grossSalary", payroll.getGrossSalary())
                    .append("taxDeduction", payroll.getTaxDeduction())
                    .append("insuranceDeduction", payroll.getInsuranceDeduction())
                    .append("otherDeductions", payroll.getOtherDeductions())
                    .append("netSalary", payroll.getNetSalary())
                    .append("paymentDate", payroll.getPaymentDate() != null ? payroll.getPaymentDate().toString() : null)
                    .append("status", payroll.getStatus());

            collection.insertOne(doc);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding payroll: " + e.getMessage());
            return false;
        }
    }

    public Payroll getPayrollByEmployeeAndMonth(String employeeId, YearMonth month) {
        Document doc = collection.find(
                Filters.and(
                        Filters.eq("employeeId", employeeId),
                        Filters.eq("payrollMonth", month.toString())
                )
        ).first();
        return documentToPayroll(doc);
    }

    public List<Payroll> getPayrollsByEmployee(String employeeId) {
        List<Payroll> payrolls = new ArrayList<>();
        FindIterable<Document> docs = collection.find(Filters.eq("employeeId", employeeId));

        for (Document doc : docs) {
            Payroll payroll = documentToPayroll(doc);
            if (payroll != null) {
                payrolls.add(payroll);
            }
        }
        return payrolls;
    }

    public List<Payroll> getPayrollsByMonth(YearMonth month) {
        List<Payroll> payrolls = new ArrayList<>();
        FindIterable<Document> docs = collection.find(Filters.eq("payrollMonth", month.toString()));

        for (Document doc : docs) {
            Payroll payroll = documentToPayroll(doc);
            if (payroll != null) {
                payrolls.add(payroll);
            }
        }
        return payrolls;
    }

    public List<Payroll> getAllPayrolls() {
        List<Payroll> payrolls = new ArrayList<>();
        FindIterable<Document> docs = collection.find();

        for (Document doc : docs) {
            Payroll payroll = documentToPayroll(doc);
            if (payroll != null) {
                payrolls.add(payroll);
            }
        }
        return payrolls;
    }

    public boolean updatePayroll(Payroll payroll) {
        try {
            Document updateDoc = new Document()
                    .append("grossSalary", payroll.getGrossSalary())
                    .append("taxDeduction", payroll.getTaxDeduction())
                    .append("insuranceDeduction", payroll.getInsuranceDeduction())
                    .append("otherDeductions", payroll.getOtherDeductions())
                    .append("netSalary", payroll.getNetSalary())
                    .append("status", payroll.getStatus())
                    .append("paymentDate", payroll.getPaymentDate() != null ? payroll.getPaymentDate().toString() : null);

            Document update = new Document("$set", updateDoc);
            collection.updateOne(Filters.eq("_id", payroll.getId()), update);
            return true;
        } catch (Exception e) {
            System.err.println("Error updating payroll: " + e.getMessage());
            return false;
        }
    }

    public boolean deletePayroll(ObjectId id) {
        try {
            collection.deleteOne(Filters.eq("_id", id));
            return true;
        } catch (Exception e) {
            System.err.println("Error deleting payroll: " + e.getMessage());
            return false;
        }
    }

    public double getTotalPayrollAmount(YearMonth month) {
        List<Payroll> payrolls = getPayrollsByMonth(month);
        return payrolls.stream().mapToDouble(Payroll::getNetSalary).sum();
    }

    private Payroll documentToPayroll(Document doc) {
        if (doc == null) {
            return null;
        }

        Payroll payroll = new Payroll();
        payroll.setId((ObjectId) doc.get("_id"));
        payroll.setEmployeeId(doc.getString("employeeId"));
        payroll.setPayrollMonth(YearMonth.parse(doc.getString("payrollMonth")));
        payroll.setBaseSalary(doc.getDouble("baseSalary"));
        payroll.setHoursWorked(doc.getDouble("hoursWorked"));
        payroll.setGrossSalary(doc.getDouble("grossSalary"));
        payroll.setTaxDeduction(doc.getDouble("taxDeduction"));
        payroll.setInsuranceDeduction(doc.getDouble("insuranceDeduction"));
        payroll.setOtherDeductions(doc.getDouble("otherDeductions"));
        payroll.setNetSalary(doc.getDouble("netSalary"));

        String paymentDateStr = doc.getString("paymentDate");
        if (paymentDateStr != null && !paymentDateStr.equals("null")) {
            payroll.setPaymentDate(LocalDate.parse(paymentDateStr));
        }

        payroll.setStatus(doc.getString("status"));
        return payroll;
    }
}
