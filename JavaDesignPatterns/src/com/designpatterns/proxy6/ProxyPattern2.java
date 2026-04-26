package com.designpatterns.proxy6;

//Abstract class Subject
abstract class Subject2
{
	public abstract void doSomeWork();
}
//ConcreteSubject class
class ConcreteSubject2 extends Subject2
{
	@Override
	public void doSomeWork() 
	{
		System.out.println("doSomeWork() inside ConcreteSubject is invoked");
	}
}

/**
* 
* Proxy Class
* It will try to invoke the doSomeWork() of a ConcreteSubject instance *
*/

class Proxy2 extends Subject2
{
	static Subject2 cs;
	static int count=0;//A counter to track the number of instances
	public Proxy2()
	{
		//Instantiating inside the constructor
		cs = new ConcreteSubject2();
		count ++;
	}

	@Override
	public void doSomeWork() 
	{
		System.out.println("Proxy call happening now...");
		//Lazy initialization:We'll not instantiate until the method is called
		/*if (cs == null)
		{
			cs = new ConcreteSubject2();
			count ++;
		}*/
		cs.doSomeWork();
	}
}

/**
* 
* The client is talking to a ConcreteSubject instance 
* through a proxy method.
*/
public class ProxyPattern2 {
	public static void main(String[] args) {
		System.out.println("***Proxy Pattern Demo without lazy instantiation***\n");
		//System.out.println("***Proxy Pattern Demo with lazy instantiation***\n");
		Proxy2 px = new Proxy2();
		px.doSomeWork();
		//2nd proxy instance
		Proxy2 px2 = new Proxy2();
		px2.doSomeWork();

		System.out.println("Instance Count="+Proxy2.count);
	}
}

