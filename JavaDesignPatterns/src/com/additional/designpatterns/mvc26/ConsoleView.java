package com.additional.designpatterns.mvc26;

import java.util.List;

//ConsoleView class

public class ConsoleView implements View
{
	@Override
	public void showEnrolledEmployees(List<Employee> enrolledEmployees)
	{
		System.out.println("\n ***This is a console view of currently enrolled employees.*** ");
		for( Employee employee : enrolledEmployees)
		{
			System.out.println(employee);
		}
		System.out.println("---------------------");
	}
}