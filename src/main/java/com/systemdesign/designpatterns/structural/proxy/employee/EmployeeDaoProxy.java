package com.systemdesign.designpatterns.structural.proxy.employee;

/**
 * Proxy (a protection proxy).
 *
 * Implements the SAME interface as the real object and holds a reference to it.
 * Before forwarding any call, it checks the client's Role. If the role is
 * allowed, it delegates to the real EmployeeDaoImpl; otherwise it blocks the
 * call with an AccessDeniedException — the real object is never touched.
 *
 * Access rules:
 *   - ADMIN : may create AND read
 *   - USER  : may read only
 *
 * The client interacts with this exactly as if it were the real DAO, so the
 * access control is added transparently, without changing EmployeeDaoImpl.
 */
public class EmployeeDaoProxy implements EmployeeDao {

    private final EmployeeDao realDao;
    private final Role role;

    public EmployeeDaoProxy(Role role) {
        this.realDao = new EmployeeDaoImpl();
        this.role = role;
    }

    @Override
    public void createEmployee(Employee employee) {
        // Only an ADMIN is allowed to write.
        if (role != Role.ADMIN) {
            throw new AccessDeniedException(
                    role + " is not allowed to create employees. ADMIN required.");
        }
        realDao.createEmployee(employee);
    }

    @Override
    public Employee getEmployeeInfo(int employeeId) {
        // Both ADMIN and USER may read.
        if (role != Role.ADMIN && role != Role.USER) {
            throw new AccessDeniedException(
                    role + " is not allowed to read employee info.");
        }
        return realDao.getEmployeeInfo(employeeId);
    }
}
