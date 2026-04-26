package com.solid.designpatterns.dependencyinversion.bade2;

public class DataAccessFactory {
    public static DataAccess GetDataAccessObj() {
        return new DataAccess();
    }
}
