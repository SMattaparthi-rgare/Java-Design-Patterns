package com.designpatterns.abstractfactory5;

interface Dog1
{
	void speak();        
	void preferredAction();
}

interface Tiger1
{
	void speak();        
	void preferredAction();
}

//Types of Dogs-wild dogs and pet dogs
class WildDog1 implements Dog1
{
	@Override
	public void speak() 
	{
		System.out.println("Wild Dog says loudly: Bow-Wow.");

	}
	@Override
	public void preferredAction()
	{
		System.out.println("Wild Dogs prefer to roam freely in jungles.\n");

	}
}
class PetDog1 implements Dog1
{
	@Override
	public void speak() 
	{
		System.out.println("Pet Dog says softly: Bow-Wow.");		
	}
	@Override
	public void preferredAction()
	{
		System.out.println("Pet Dogs prefer to stay at home.\n");

	}        
}
//Types of Tigers-wild tigers and pet tigers
class WildTiger1 implements Tiger1
{
	public WildTiger1(String color) 
	{
		System.out.println("A wild tiger with "+ color+ " is created.");
	}
	@Override
	public void speak()
	{
		System.out.println("Wild Tiger says loudly: Halum.");

	}
	@Override
	public void preferredAction()
	{
		System.out.println("Wild Tigers prefer hunting in jungles.\n");

	}
}
class PetTiger1 implements Tiger1
{
	public PetTiger1(String color) 
	{
		System.out.println("A pet tiger with "+ color+ " is created.");
	}
	@Override
	public void speak() 
	{
		System.out.println("Pet Tiger says softly: Halum.");

	}
	@Override
	public void preferredAction()
	{
		System.out.println("Pet Tigers play in the animal circus.\n");
	}        
}

//Abstract Factory
interface AnimalFactory1
{
	Dog1 createDog();
	Tiger1 createTiger(String color);
}
//Concrete Factory-Wild Animal Factory
class WildAnimalFactory1 implements AnimalFactory1
{
	@Override
	public Dog1 createDog()
	{
		return new WildDog1();
	}
	@Override
	public Tiger1 createTiger(String color)
	{
		return new WildTiger1(color);
	}

}
//Concrete Factory-Pet Animal Factory
class PetAnimalFactory1 implements AnimalFactory1
{
	@Override
	public Dog1 createDog() 
	{
		return new PetDog1();
	}
	@Override
	public Tiger1 createTiger(String color)
	{
		return new PetTiger1(color);
	}
}
//Client

class AbstractFactoryPatternModified2 {
	    public static void main(String[] args) {
		AnimalFactory1 myAnimalFactory;
		Dog1 myDog;
		Tiger1 myTiger;
		System.out.println("***Abstract Factory Pattern Demo***\n");
		//Making a wild dog through WildAnimalFactory
		myAnimalFactory = new WildAnimalFactory1();
		myDog = myAnimalFactory.createDog();            
		myDog.speak();
		myDog.preferredAction();
		//Making a wild tiger through WildAnimalFactory
		//myTiger = myAnimalFactory.createTiger();
		myTiger = myAnimalFactory.createTiger("white and black stripes");        
		myTiger.speak();
		myTiger.preferredAction();

		System.out.println("******************");

		//Making a pet dog through PetAnimalFactory		
		myAnimalFactory = new PetAnimalFactory1();		
		myDog = myAnimalFactory.createDog();            
		myDog.speak();
		myDog.preferredAction();
		//Making a pet tiger through PetAnimalFactory
		myTiger = myAnimalFactory.createTiger("golden and cinnamon stripes");        
		myTiger.speak();
		myTiger.preferredAction();

	}

}

