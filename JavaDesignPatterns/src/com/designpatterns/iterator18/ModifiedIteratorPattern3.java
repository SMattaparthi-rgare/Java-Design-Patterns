package com.designpatterns.iterator18;

import java.util.Iterator;
import java.util.LinkedList;

class Employee2
{
	private String name;
	private int id;
	private double salary;
	public Employee2(String name, int id, double salary )
	{
		this.name=name;
		this.id=id;
		this.salary=salary;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString(){
		return "Employee Name: "+this.getName()+", ID: "+this.getId()+ " and salary: "+this.getSalary()+"$";
	}
}
interface DataBase2
{
	EmployeeIterator2 createIterator(); 
}
class EmployeeDatabase2 implements DataBase2
{
	private LinkedList<Employee2> employeeList;

	public EmployeeDatabase2()
	{           
		employeeList = new LinkedList<Employee2>();		
		employeeList.add(new Employee2("Ron",1, 1000.25));
		employeeList.add(new Employee2("Jack",2, 2000.5));
		employeeList.add(new Employee2("Ambrose",3, 3000.75));
		employeeList.add(new Employee2("Jian",4, 2550.0));
		employeeList.add(new Employee2("Alex",5, 753.83));		
	}	
	public EmployeeIterator2 createIterator()
	{
		return new EmployeeIterator2(employeeList);
	}
}

class EmployeeIterator2 implements Iterator<Employee2>
{
	private LinkedList<Employee2> employeeList;
	private int position;
	public EmployeeIterator2(LinkedList<Employee2> employeeList)
	{
		this.employeeList= employeeList;
		position = 0;
	}
	//@Override
	public void first()
	{
		position = 0;
	}	

	//@Override
	public Employee2 currentItem()
	{
		return employeeList.get(position);
	}	

	@Override
	public Employee2 next() 
	{
		return employeeList.get(position++);
	}
	@Override
	public boolean hasNext() {
		if(position >= employeeList.size())
			return false;
		return true;
	}
}

public class ModifiedIteratorPattern3 {

	public static void main(String[] args) {
		System.out.println("***Modified Iterator Pattern Demo.Example-2.***");        
		DataBase2 employeesList = new EmployeeDatabase2();

		EmployeeIterator2 iteratorForEmployee = employeesList.createIterator();
		System.out.println("\n -----Employee details are as follows-----\n");		

		while (iteratorForEmployee.hasNext())
		{
			System.out.println(iteratorForEmployee.next());
		}	

	}
}




