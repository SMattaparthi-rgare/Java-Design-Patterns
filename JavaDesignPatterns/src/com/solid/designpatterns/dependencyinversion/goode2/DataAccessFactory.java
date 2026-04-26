package com.solid.designpatterns.dependencyinversion.goode2;

public class DataAccessFactory {
    public static ICustomerDataAccess GetCustomerDataAccessObj()
    {
        return new CustomerDataAccess();
    }
}
