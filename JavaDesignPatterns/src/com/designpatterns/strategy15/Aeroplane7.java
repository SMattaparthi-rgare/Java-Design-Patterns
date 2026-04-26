package com.designpatterns.strategy15;

public class Aeroplane7 extends Vehicle5
{
	public Aeroplane7()
	{
		transportMedium= new AirTransport3();
	}

	@Override
	public void showMe() {
		System.out.println("I am an aeroplane.");

	}
}