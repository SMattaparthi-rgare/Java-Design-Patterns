package com.designpatterns.proxy6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Abstract class Subject
abstract class Subject1
{
	public abstract void doSomeWork();
}
//ConcreteSubject class
class ConcreteSubject1 extends Subject1
{
	@Override
	public void doSomeWork() 
	{
		System.out.println("doSomeWork() inside ConcreteSubject is invoked.");
	}
}

/**
 * 
 * Proxy Class:It will try to invoke the doSomeWork() 
 * of a ConcreteSubject instance *
 */
class ModifiedProxy1 extends Subject1
{
	static Subject1 cs;
	//String[] registeredUsers;
	String currentUser;
	List<String> registeredUsers;
	//Or, simply create this mutable list in one step
	//List<String> registeredUsers=new ArrayList<String>(Arrays.asList( "Admin","Rohit","Sam"));
	public ModifiedProxy1(String currentUser)
	{
		//Registered users are Admin, Rohit and Sam only.
		registeredUsers = new ArrayList<String>();
		registeredUsers.add("Admin");
		registeredUsers.add("Rohit");
		registeredUsers.add("Sam");		
		this.currentUser = currentUser;
	}
	@Override
	public void doSomeWork() 
	{
		System.out.println("\n Proxy call happening now...");
		System.out.println(currentUser+" wants to invoke a proxy method.");
		if (registeredUsers.contains(currentUser))
		{
			//Lazy initialization:We'll not instantiate until the method is called
			if (cs == null)
			{
				cs = new ConcreteSubject1();				
			}
			//Allow the registered user to invoke the method
			cs.doSomeWork();
		}
		else
		{
			System.out.println("Sorry "+ currentUser+ " , you do not have access rights.");
		}
	}
}

/**
 *
 * The client is talking to a ConcreteSubject instance 
 * through a proxy method.
 */
public class ModifiedProxyPattern3 {

	public static void main(String[] args) {
		System.out.println("***Modified Proxy Pattern Demo***\n");
		//Admin is an authorized user
		ModifiedProxy1 px1 = new ModifiedProxy1("Admin");
		px1.doSomeWork();
		//Robin is an unauthorized user
		ModifiedProxy1 px2 = new ModifiedProxy1("Robin");
		px2.doSomeWork();

	}

}