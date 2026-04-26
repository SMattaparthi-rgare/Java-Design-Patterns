package com.additional.designpatterns.mvc26;


//Controller
public interface Controller
{
	void displayEnrolledEmployees();
	void addEmployee(Employee employee);
	void removeEmployee(String employeeId);
}
