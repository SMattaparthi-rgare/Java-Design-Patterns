package com.designpatterns.strategy15;

//Context class
public abstract class Vehicle5 
{
	//A context object contains reference variable/s
	//for the strategy object/s interface type
	TransportMedium2 transportMedium;
	public Vehicle5()
	{

	}
	public void showTransportMedium()
	{
		//Delegate the task to the corresponding behavior class.
		transportMedium.transport();
	}
	//The code that does not vary.
	public void commonJob()
	{
		System.out.println("We all can be used to transport");
	}
	public abstract void showMe();

	/*
	//Additional code to explain the answer of question no 3 in the "Q&A session

	public void setTransportMedium(TransportMedium transportMedium)
	{
		this.transportMedium=transportMedium;
	}	
	*/

}
