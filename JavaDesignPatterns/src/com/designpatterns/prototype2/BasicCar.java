package com.designpatterns.prototype2;

import java.util.Random;

//Cloneable interface is a marker interface in java.lang that allows an object to be cloned using Object.clone(). 
//If a class does not implement Cloneable, calling clone() on its object throws CloneNotSupportedException.
public abstract class BasicCar implements Cloneable
{
	public String modelName;
	public int basePrice,onRoadPrice;

	public String getModelname() {
		return modelName;
	}
	public void setModelname(String modelname) {
		this.modelName = modelname;
	}

	public static int setAdditionalPrice()
	{
		int price = 0;
		Random r = new Random();
		//We will get an integer value in the range 0 to 100000
		int p = r.nextInt(100000);
		price = p;
		return price;
	}
	//Overriding clone() method by simply calling Object class clone() method.
	public BasicCar clone() throws CloneNotSupportedException
	{
		return  (BasicCar)super.clone();
	}	
}