package com.designpatterns.factormethod4;

interface Animal1
{
	void speak();
	void preferredAction();
}
class Dog1 implements Animal1
{
	public void speak()
	{
		System.out.println("Dog says: Bow-Wow.");
	}
	public void preferredAction()
	{
		System.out.println("Dogs prefer barking...\n");
	}
}
class Tiger1 implements Animal1
{
	public void speak()
	{
		System.out.println("Tiger says: Halum.");
	}
	public void preferredAction()
	{
		System.out.println("Tigers prefer hunting...\n");
	}
}
abstract class AnimalFactory1
{
    public Animal1 makeAnimal()
    {
    	System.out.println("I am inside makeAnimal() of AnimalFactory.You cannot ignore my rules.");
        /*
        At this point, it doesn't know whether it will get a Dog or a Tiger.
        It will be decided by the subclasses i.e.DogFactory or TigerFactory.
        But it knows that it will Speak and it will have a preferred way of Action.
        */
        Animal1 animal = createAnimal();
        animal.speak();
        animal.preferredAction();
        return animal;
    }    

	/*Remember that the GoF definition says "....Factory method lets a class defer instantiation to subclasses."        
In our case, the following method will create a Tiger or Dog but at this point it does not know whether 
it will get a Dog or a Tiger. This decision will be taken by the subclasses i.e.DogFactory or TigerFactory.
So,in this implementation, the following method is playing the role of a factory (of creation)*/
	public abstract Animal1 createAnimal();        
}
class DogFactory1 extends AnimalFactory1
{
	public Animal1 createAnimal()
	{
		//Creating a Dog
		return new Dog1();               
	}
}
class TigerFactory1 extends AnimalFactory1
{
	public Animal1 createAnimal()
	{
		//Creating a Tiger
		return new Tiger1();
	}
}
class ModifiedFactoryMethodPattern2 {
	public static void main(String[] args) {
		System.out.println("***Modified Factory Pattern Demo***\n");
		// Creating a Tiger Factory 
		AnimalFactory1 tigerFactory =new TigerFactory1();
		// Creating a tiger using the Factory Method
		Animal1 aTiger = tigerFactory.makeAnimal();
		//aTiger.speak();
		//aTiger.preferredAction();

		// Creating a DogFactory
		AnimalFactory1 dogFactory = new DogFactory1();
		// Creating a dog using the Factory Method 
		Animal1 aDog = dogFactory.makeAnimal();
		//aDog.speak();
		//aDog.preferredAction();
	}
}