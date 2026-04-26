package com.solid.designpatterns.dependencyinversion.goode2;

public class CustomerBusinessLogic {
    ICustomerDataAccess custDataAccess;

    public CustomerBusinessLogic() {
        custDataAccess = DataAccessFactory.GetCustomerDataAccessObj();
    }

    public String GetCustomerName(int id) {
        return custDataAccess.GetCustomerName(id);
    }
}
