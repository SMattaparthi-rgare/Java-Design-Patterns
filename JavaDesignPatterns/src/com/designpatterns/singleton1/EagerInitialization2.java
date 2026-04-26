package com.designpatterns.singleton1;

class MakeBCaptain
{
    //Early initialization
    private static final MakeBCaptain captain = new MakeBCaptain();          
    //We make the constructor private to prevent the use of "new"  
    private MakeBCaptain() 
    {
    	System.out.println("A captain is elected for your team."); 
    }
    /* Global point of access.The method getCaptain() is a public static method*/
    public static MakeBCaptain getCaptain()
    { 
    	System.out.println("You have a captain for your team."); 
    	return captain;
    }
    public static void dummyMethod()
    { 
    	System.out.println("It is a dummy method");    	
    }    
}

public class EagerInitialization2 {
	public static void main(String[] args) {
		System.out.println("***Singleton Pattern Demo With Eager Initialization***\n");
		MakeBCaptain.dummyMethod();
		/*System.out.println("Trying to make a captain for your team:");
		MakeACaptain c1 = MakeACaptain.getCaptain();		
		System.out.println("Trying to make another captain for your team:");
		MakeACaptain c2 = MakeACaptain.getCaptain();
			if (c1 == c2) 
			{ 
				System.out.println("c1 and c2 are same instance."); 
			}*/
	}
}