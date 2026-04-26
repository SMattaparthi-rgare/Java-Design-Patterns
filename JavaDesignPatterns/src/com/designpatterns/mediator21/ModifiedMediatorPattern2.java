package com.designpatterns.mediator21;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

interface Mediator1
{
	void register(Employee1 employee);	
	void sendMessage(Employee1 fromEmployee, Employee1 toEmployee,String msg) throws InterruptedException;	
}
// ConcreteMediator
class ConcreteMediator1 implements Mediator1
{
	List<Employee1> participants = new ArrayList<Employee1>();
	@Override
	public void register(Employee1 employee)
	{
		participants.add(employee);
	}     
	public void displayRegisteredEmployees()
	{
		System.out.println("At present ,registered Participants are:");
		for (Employee1 employee: participants)
		{

			System.out.println(employee.getName());
		}
	}
	@Override
	public void sendMessage(Employee1 fromEmployee,Employee1 toEmployee,String msg) throws InterruptedException
	{
		//if( fromEmployee.getClass().getSimpleName().equals("UnauthorizedUser"))
		if( fromEmployee.employeeType()=="UnauthorizedUser")
		{
			System.out.println("[ALERT Everyone] An outsider named "+ fromEmployee.getName()+" trying to send some messages to "+ toEmployee.getName());
			fromEmployee.receive(fromEmployee, ",you are not allowed to enter here.");
		}
		else if (participants.contains(fromEmployee))
		{
			System.out.println("-----"+fromEmployee.getName() +" posts some message at: "+LocalDateTime.now()+"-----");
			Thread.sleep(1000);
			//No need to inform everyone or himself
			//Only let the target receiver know
			if(participants.contains(toEmployee))
			{
				toEmployee.receive(fromEmployee,msg);	
			}
			//If target receipient does not exist
			else
			{
				System.out.println(fromEmployee.getName() +" , your target recipient does not exist");
			}
		}
		//An outsider tries to send message.
		else
		{
			System.out.println("[ALERT] An unregistered employee named "+ fromEmployee.getName()+" trying to send some messages to "+ toEmployee.getName());
			System.out.println(fromEmployee.getName()+", you need to register yourself first.");
		}
	}	
}
// Employee
abstract class Employee1
{
	private Mediator1 mediator;
	protected String name;
	private boolean authorizedUser;
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	// Constructor 
	public Employee1(Mediator1 mediator, String name, boolean authorizedUser)
	{
		this.mediator = mediator;
		this.name=name;
		this.authorizedUser=authorizedUser;
		if(authorizedUser)
		{
			mediator.register(this);
		}
	}
	//The following method name need not be same as the Mediator's method name
	public void send(Employee1 toFriend,String msg) throws InterruptedException
	{
		mediator.sendMessage(this,toFriend, msg);
	}
	//public abstract void receive(Friend fromFriend,String message);

	public void receive(Employee1 fromFriend,String message) 
	{
		System.out.println(this.name+" received a message : " + message +" from an employee "+ fromFriend.getName() +".");

	}
	public abstract String employeeType();
}
//A concrete friend
class ConcreteEmployee1 extends Employee1
{

	public ConcreteEmployee1(Mediator1 mediator, String name,boolean authorizedUser)       
	{
		super(mediator,name, authorizedUser);		
	}
	@Override
	public String employeeType() 
	{
		return "ConcreteEmployee";		
	}	
}
//Unauthorized user
class UnauthorizedUser1 extends Employee1
{
	public UnauthorizedUser1(Mediator1 mediator, String name)       
	{
		//The user is always treated an unauthorized user.So, the flag is false always.
		super(mediator,name, false);		
	}

	@Override
	public void receive(Employee1 fromEmployee,String message) 
	{
		System.out.println(this.name + message);

	}
	@Override
	public String employeeType() 
	{
		return "UnauthorizedUser";		
	}
}

public class ModifiedMediatorPattern2 {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("***Mediator Pattern Demo***\n");

		ConcreteMediator1 mediator = new ConcreteMediator1();

		Employee1 Amit = new ConcreteEmployee1(mediator, "Amit", true);
		Employee1 Sohel = new ConcreteEmployee1(mediator, "Sohel",true);
		Employee1 Raghu = new ConcreteEmployee1(mediator, "Raghu",true);
		//Unauthorized user
		Employee1 Jack = new ConcreteEmployee1(mediator, "Jack",false);
		//Only two parameter needed to pass in the following case.
		Employee1 Divya = new UnauthorizedUser1(mediator, "Divya");

		//Displaying the participant's list
		mediator.displayRegisteredEmployees();

		System.out.println("Communication starts among participants...");
		Amit.send(Sohel,"Hi Sohel,can we discuss the mediator pattern?");
		Sohel.send(Amit,"Hi Amit,Yup, we can discuss now.");
		//Boss sending messages to each of them individually
		Raghu.send(Amit,"Please get back to work quickly.");
		Raghu.send(Sohel,"Please get back to work quickly.");

		//An unregistered employee(Jack) and an outsider(Divya) are also trying to participate.
		Jack.send(Amit,"Hello Guys..");
		Divya.send(Raghu, "Hi Raghu");

	}
}