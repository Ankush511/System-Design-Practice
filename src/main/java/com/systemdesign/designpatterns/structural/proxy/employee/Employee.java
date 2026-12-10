package com.systemdesign.designpatterns.structural.proxy.employee;

/**
 * Entity.
 *
 * A plain data object that the DAO reads and writes. "designation" is the
 * employee's job title — kept separate from the access-control Role so the
 * two ideas don't get confused.
 */
public class Employee {
    private final int id;
    private final String name;
    private final String designation;

    public Employee(int id, String name, String designation) {
        this.id = id;
        this.name = name;
        this.designation = designation;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', designation='" + designation + "'}";
    }
}
