package com.designpatterns.adapter8;

import java.util.ArrayList;
import java.util.List;

interface RectInterface2
{
	void aboutRectangle();
	double calculateAreaOfRectangle();	
}

class Rectangle2 implements RectInterface2
{
	public double length;
	public double width;
	public Rectangle2(double length, double width)
	{
		this.length = length;
		this.width = width;
	}

	@Override
	public void aboutRectangle() 
	{
		System.out.println("Rectangle object with length: "+ this.length +" unit and width :" +this.width+ " unit.");

	}

	@Override
	public double calculateAreaOfRectangle() 
	{
		return length * width;
	}
}


interface TriInterface2
{
	void aboutTriangle();
	double calculateAreaOfTriangle();
}
class Triangle2 implements TriInterface2
{
	public double base;//base
	public double height;//height
	public Triangle2(double base, double height)
	{
		this.base = base;
		this.height = height;
	}

	@Override
	public void aboutTriangle() {
		System.out.println("Triangle object with base: "+ this.base +" unit and height :" +this.height+ " unit.");

	}

	@Override
	public double calculateAreaOfTriangle() {
		return 0.5 * base * height;
	}
}

/*TriangleAdapter is implementing RectInterface.
 So, it needs to implement all the methods defined
in the target interface.*/
class TriangleClassAdapter2 extends Triangle2 implements RectInterface2
{
	public TriangleClassAdapter2(double base, double height) {
		super(base, height);		
	}

	@Override
	public void aboutRectangle()
	{
		aboutTriangle();
	}
	@Override
	public double calculateAreaOfRectangle()
	{
		return calculateAreaOfTriangle();
	}

}
class AdapterClass3 {
	public static void main(String[] args) {
		System.out.println("*** Class Adapter Pattern Demo in Java ***\n");
		Rectangle2 rectangle = new Rectangle2(20, 10);
		System.out.println("Area of Rectangle is :  "+ rectangle.calculateAreaOfRectangle()+" Square unit.");
		Triangle2 triangle = new Triangle2(10,5);
		System.out.println("Area of Triangle is : "+triangle.calculateAreaOfTriangle()+ " Square unit.");
		RectInterface2 adapter = new TriangleClassAdapter2(triangle.base,triangle.height);
		//Passing a Triangle instead of a Rectangle
		System.out.println("Area of Triangle using the triangle adapter is : "+getArea(adapter)+" Square unit.");

		//Some Additional code (Optional) to show the power of adapter pattern
		List<RectInterface2> rectangleObjects=new ArrayList<RectInterface2>();
		rectangleObjects.add(rectangle);
		//rectangleObjects.add(triangle);//Error
		rectangleObjects.add(adapter);//Ok
		System.out.println("");
		System.out.println("*****Current objects in the system are:******");
		for(RectInterface2 rectObjects:rectangleObjects)
		{
			rectObjects.aboutRectangle();
		}	
	}
	/*getArea(RectInterface r) method  does not know that through TriangleAdapter , 
    it is getting a Triangle  object instead of a Rectangle object*/
	static double getArea(RectInterface2 r)
	{
		//r.aboutRectangle();
		return r.calculateAreaOfRectangle();
	}
}

