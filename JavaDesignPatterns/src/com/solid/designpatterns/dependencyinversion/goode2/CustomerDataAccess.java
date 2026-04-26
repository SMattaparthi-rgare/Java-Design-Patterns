package com.solid.designpatterns.dependencyinversion.goode2;

public class CustomerDataAccess implements ICustomerDataAccess {
    public CustomerDataAccess() {
    }

    public String GetCustomerName(int id) {
        return "Dummy Customer Name";
    }
}
