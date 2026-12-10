package com.systemdesign.designpatterns.structural.proxy.employee;

/**
 * The access level a client acts with. The proxy uses this to decide which
 * operations it will forward to the real object.
 */
public enum Role {
    ADMIN,
    USER
}
