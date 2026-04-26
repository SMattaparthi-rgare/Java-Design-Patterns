package com.additional.designpatterns.nullobject25;
//Faulty Program

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Vehicle1
{
	void travel();
}
class Bus1 implements Vehicle1
{
	public static int busCount = 0;
	public Bus1()
	{
		busCount++;
	}
	@Override
	public void travel()
	{
		System.out.println("Let us travel with a bus");
	}	
}
class Train1 implements Vehicle1
{
	public static int trainCount = 0;
	public Train1()
	{
		trainCount++;
	}
	@Override
	public void travel()
	{
		System.out.println("Let us travel with a train");
	}
}
//The following class is used in Q&A session
class NullVehicle1 implements Vehicle1
{
	@Override
	public void travel()
	{
		//Do nothing
	}
}



public class NeedForNullObjectPattern2 {

	public static void main(String[] args) {
		System.out.println("***Need for Null Object Pattern Demo***\n");
		String input = null;
		int totalObjects = 0;
         /*
		//Another context discussed in Q&A session
		List<Vehicle> vehicleList=new ArrayList<Vehicle>();
		vehicleList.add(new Bus());
		vehicleList.add(new Train());
		//vehicleList.add(null);
		vehicleList.add(new NullVehicle());
		for( Vehicle vehicle : vehicleList)
		{
			vehicle.travel();
		}

        */
		while (true)
		{
			System.out.println("Enter your choice( Type 'a' for Bus, 'b' for Train ) ");
			Scanner scanner=new Scanner(System.in);
			input = scanner.nextLine();
			Vehicle1 vehicle = null;
			switch (input.toLowerCase())
			{
			case "a":
				vehicle = new Bus1();
				break;
			case "b":
				vehicle = new Train1();
				break;                    
			}
			totalObjects = Bus1.busCount + Train1.trainCount;
			//A immediate remedy
			//if(vehicle !=null)
			//{
			vehicle.travel(); 
			//}
			System.out.println("Total number of objects created in the system is : "+ totalObjects);
			//scanner.close();		

		}



	}
}
