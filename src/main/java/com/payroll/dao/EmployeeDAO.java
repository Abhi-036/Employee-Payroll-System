package com.payroll.dao;

import com.mongodb.BasicDBObject;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.payroll.config.MongoDBConfig;
import com.payroll.model.Employee;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    private static final String COLLECTION_NAME = "employees";
    private MongoCollection<Document> collection;

    public EmployeeDAO() {
        this.collection = MongoDBConfig.getDatabase().getCollection(COLLECTION_NAME);
    }

    public boolean addEmployee(Employee employee) {
        try {
            Document doc = new Document()
                    .append("employeeId", employee.getEmployeeId())
                    .append("name", employee.getName())
                    .append("position", employee.getPosition())
                    .append("department", employee.getDepartment())
                    .append("baseSalary", employee.getBaseSalary())
                    .append("hourlyRate", employee.getHourlyRate())
                    .append("dateOfJoining", employee.getDateOfJoining().toString())
                    .append("email", employee.getEmail())
                    .append("phoneNumber", employee.getPhoneNumber())
                    .append("active", employee.isActive());

            collection.insertOne(doc);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding employee: " + e.getMessage());
            return false;
        }
    }

    public Employee getEmployeeById(String employeeId) {
        Document doc = collection.find(Filters.eq("employeeId", employeeId)).first();
        return documentToEmployee(doc);
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        FindIterable<Document> docs = collection.find();

        for (Document doc : docs) {
            Employee emp = documentToEmployee(doc);
            if (emp != null) {
                employees.add(emp);
            }
        }
        return employees;
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        List<Employee> employees = new ArrayList<>();
        FindIterable<Document> docs = collection.find(Filters.eq("department", department));

        for (Document doc : docs) {
            Employee emp = documentToEmployee(doc);
            if (emp != null) {
                employees.add(emp);
            }
        }
        return employees;
    }

    public boolean updateEmployee(Employee employee) {
        try {
            Document updateDoc = new Document()
                    .append("name", employee.getName())
                    .append("position", employee.getPosition())
                    .append("department", employee.getDepartment())
                    .append("baseSalary", employee.getBaseSalary())
                    .append("hourlyRate", employee.getHourlyRate())
                    .append("email", employee.getEmail())
                    .append("phoneNumber", employee.getPhoneNumber())
                    .append("active", employee.isActive());

            Document update = new Document("$set", updateDoc);
            collection.updateOne(Filters.eq("employeeId", employee.getEmployeeId()), update);
            return true;
        } catch (Exception e) {
            System.err.println("Error updating employee: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteEmployee(String employeeId) {
        try {
            collection.deleteOne(Filters.eq("employeeId", employeeId));
            return true;
        } catch (Exception e) {
            System.err.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }

    public boolean deactivateEmployee(String employeeId) {
        try {
            Document update = new Document("$set", new Document("active", false));
            collection.updateOne(Filters.eq("employeeId", employeeId), update);
            return true;
        } catch (Exception e) {
            System.err.println("Error deactivating employee: " + e.getMessage());
            return false;
        }
    }

    public long getTotalEmployeeCount() {
        return collection.countDocuments();
    }

    public long getActiveEmployeeCount() {
        return collection.countDocuments(Filters.eq("active", true));
    }

    private Employee documentToEmployee(Document doc) {
        if (doc == null) {
            return null;
        }

        Employee emp = new Employee();
        emp.setId((ObjectId) doc.get("_id"));
        emp.setEmployeeId(doc.getString("employeeId"));
        emp.setName(doc.getString("name"));
        emp.setPosition(doc.getString("position"));
        emp.setDepartment(doc.getString("department"));
        emp.setBaseSalary(doc.getDouble("baseSalary"));
        emp.setHourlyRate(doc.getDouble("hourlyRate"));
        emp.setDateOfJoining(LocalDate.parse(doc.getString("dateOfJoining")));
        emp.setEmail(doc.getString("email"));
        emp.setPhoneNumber(doc.getString("phoneNumber"));
        emp.setActive(doc.getBoolean("active"));

        return emp;
    }
}
