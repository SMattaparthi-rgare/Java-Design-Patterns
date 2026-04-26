package com.solid.designpatterns.interfacesegregation.badd2;

/**
 * Any new operation introduce in print task interface makes
 * all the client to implement newly added method.
 */
public interface PrintTasks {

    boolean printContent(String content);

    boolean scanContent(String content);

    boolean faxContent(String content);

    boolean photoCopyContent(String content);

    boolean printDuplexContent(String content);
}
