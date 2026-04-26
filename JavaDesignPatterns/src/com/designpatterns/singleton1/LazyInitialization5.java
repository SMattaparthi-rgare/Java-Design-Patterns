package com.designpatterns.singleton1;

//Java Code to create singleton class
//With Lazy initialization
class LazyInitialization {

	  //private instance, so that it can be
	  // accessed by only by getInstance() method
	  private static LazyInitialization instance;
	 
	  private LazyInitialization()
	  {
	    // private constructor
	  }
	 
	  //method to return instance of class
	  public static LazyInitialization getInstance()
	  {
	    if (instance == null)
	    {
	      // if instance is null, initialize
	      instance = new LazyInitialization();
	    }
	    return instance;
	  }
	  
	  public void showMessage(){
	      System.out.println("This is a Singleton Class");
	   }
}

public class LazyInitialization5 {
	public static void main(String[] args) {
		System.out.println("***Singleton Pattern Demo With Lazy Initialization***\n");
		
		LazyInitialization c1 = LazyInitialization.getInstance();
		c1.showMessage();
		LazyInitialization c2 = LazyInitialization.getInstance();
		c2.showMessage();
			if (c1 == c2) 
			{ 
				System.out.println("c1 and c2 are same instance."); 
			}
	}
}