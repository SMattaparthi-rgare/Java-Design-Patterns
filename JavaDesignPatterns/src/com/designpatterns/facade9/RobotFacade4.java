package com.designpatterns.facade9;

public class RobotFacade4
{
	RobotColor3 rColor;
	RobotHands5 rHands ;
	RobotBody2 rBody;
	public RobotFacade4()
	{
		rColor = new RobotColor3();
		rHands = new RobotHands5();
		rBody = new RobotBody2();

	}
	//Constructing a Milano Robot
	public void constructMilanoRobot()
	{
		RobotBody2.createRobot();
		System.out.println("Creation of a Milano Robot Start.");
		rColor.setDefaultColor();
		rHands.setMilanoHands();
		rBody.createHands();
		rBody.createRemainingParts();
		System.out.println(" Milano Robot Creation End.");
		System.out.println();
	}
	//Constructing a Robonaut Robot
	public void constructRobonautRobot()
	{
		RobotBody2.createRobot();
		System.out.println("Initiating the creational process of a Robonaut Robot.");
		rColor.setGreenColor();
		rHands.setRobonautHands();
		rBody.createHands();
		rBody.createRemainingParts();
		System.out.println("A Robonaut Robot is created.");
		System.out.println();
	}
	//Destroying a Milano Robot
	public void destroyMilanoRobot()
	{
		RobotBody2.destroyRobot();
		System.out.println(" Milano Robot's destruction process is started.");
		rHands.resetMilanoHands();
		rBody.destroyHands();
		rBody.destroyRemainingParts();            
		System.out.println(" Milano Robot's destruction process is over.");
		System.out.println();
	}
	//Destroying a Robonaut Robot
	public void destroyRobonautRobot()
	{
		RobotBody2.destroyRobot();
		System.out.println(" Initiating a Robonaut Robot's destruction process.");
		rHands.resetRobonautHands();
		rBody.destroyHands();
		rBody.destroyRemainingParts();
		System.out.println(" A Robonaut Robot is destroyed.");
		System.out.println();
	}

}
