package com.designpatterns.strategy15;

//This class represents an algorithm/behavior.
public class WaterTransport4 implements TransportMedium2
{
	@Override
	public void transport() 
	{
		System.out.println("I am transporting in water.");		
	}
}
