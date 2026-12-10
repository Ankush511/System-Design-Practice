package com.systemdesign.designpatterns.structural.proxy.employee;

/**
 * Subject interface.
 *
 * The common type shared by the real object (EmployeeDaoImpl) and the proxy
 * (EmployeeDaoProxy). Because the proxy implements the SAME interface, the
 * client can hold an EmployeeDao reference and never know whether it is talking
 * to the real object directly or going through a proxy.
 */
public interface EmployeeDao {
    void createEmployee(Employee employee);
    Employee getEmployeeInfo(int employeeId);
}
