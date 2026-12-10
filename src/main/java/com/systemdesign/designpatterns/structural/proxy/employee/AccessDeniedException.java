package com.systemdesign.designpatterns.structural.proxy.employee;

/**
 * Thrown by the proxy when a client's role is not allowed to perform an
 * operation. Unchecked on purpose, so the EmployeeDao interface itself stays
 * free of any access-control concern — only the proxy knows about it.
 */
public class AccessDeniedException extends RuntimeException {
    public AccessDeniedException(String message) {
        super(message);
    }
}
