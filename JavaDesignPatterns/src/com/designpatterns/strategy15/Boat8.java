package com.designpatterns.strategy15;

public class Boat8 extends Vehicle5
{
	public Boat8()
	{
		transportMedium= new WaterTransport4();
	}
	@Override
	public void showMe() {
		System.out.println("I am a boat.");
		
	}
}
