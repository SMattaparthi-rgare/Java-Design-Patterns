package com.designpatterns.facade9;

public class FacadePattern1 {
	public static void main(String[] args) {
		System.out.println("***Facade Pattern Demo***\n");
		//Creating Robots
		RobotFacade4 milanoRobotFacade = new RobotFacade4();
		milanoRobotFacade.constructMilanoRobot();
		RobotFacade4 robonautRobotFacade = new RobotFacade4();
		robonautRobotFacade.constructRobonautRobot();
		//Destroying robots
		milanoRobotFacade.destroyMilanoRobot();
		robonautRobotFacade.destroyRobonautRobot();
	}
}