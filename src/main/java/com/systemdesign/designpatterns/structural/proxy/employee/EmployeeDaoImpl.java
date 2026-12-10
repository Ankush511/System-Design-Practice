package com.systemdesign.designpatterns.structural.proxy.employee;

import java.util.HashMap;
import java.util.Map;

/**
 * Real Subject.
 *
 * The object that does the actual work — here, reading and writing employees in
 * a (pretend) data store. It knows NOTHING about roles or access control; its
 * only job is the real database operation. All the guarding lives in the proxy.
 */
public class EmployeeDaoImpl implements EmployeeDao {

    // Stands in for a real database table.
    private final Map<Integer, Employee> store = new HashMap<>();

    public EmployeeDaoImpl() {
        // Seed a couple of rows so reads have something to return.
        store.put(1, new Employee(1, "Ankush", "SDE-2"));
        store.put(2, new Employee(2, "Arun", "Engineering Manager"));
    }

    @Override
    public void createEmployee(Employee employee) {
        store.put(employee.getId(), employee);
        System.out.println("[DB] Saved " + employee);
    }

    @Override
    public Employee getEmployeeInfo(int employeeId) {
        System.out.println("[DB] Fetching employee with id=" + employeeId);
        return store.get(employeeId);
    }
}
