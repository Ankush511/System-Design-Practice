package com.systemdesign.designpatterns.structural.proxy.employee;

/**
 * Client.
 *
 * Demonstrates the Proxy pattern. The client only ever uses the EmployeeDao
 * interface, obtained from a proxy created for a given Role. It never creates
 * an EmployeeDaoImpl itself — the proxy decides whether each call is allowed to
 * reach the real object.
 */
public class EmployeeClient {

    public static void main(String[] args) {
        // ---- Acting as ADMIN: full access ----
        System.out.println("===== Logged in as ADMIN =====");
        EmployeeDao adminDao = new EmployeeDaoProxy(Role.ADMIN);

        adminDao.createEmployee(new Employee(3, "Animesh", "SDE-1")); // allowed
        System.out.println("Read -> " + adminDao.getEmployeeInfo(1)); // allowed

        // ---- Acting as USER: read-only ----
        System.out.println("\n===== Logged in as USER =====");
        EmployeeDao userDao = new EmployeeDaoProxy(Role.USER);

        System.out.println("Read -> " + userDao.getEmployeeInfo(2)); // allowed

        try {
            userDao.createEmployee(new Employee(4, "Sam", "Intern")); // blocked
        } catch (AccessDeniedException e) {
            System.out.println("Create blocked -> " + e.getMessage());
        }
    }
}
