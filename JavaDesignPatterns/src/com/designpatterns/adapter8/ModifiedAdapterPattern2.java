package com.designpatterns.adapter8;

import java.util.ArrayList;
import java.util.List;

interface RectInterface
{
	void aboutRectangle();
	double calculateAreaOfRectangle();	
}
class Rectangle1 implements RectInterface
{
	public double length;
	public double width;
	public Rectangle1(double length, double width)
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


interface TriInterface
{
	void aboutTriangle();
	double calculateAreaOfTriangle();
}
class Triangle1 implements TriInterface
{
	public double base;//base
	public double height;//height
	public Triangle1(double base, double height)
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
class TriangleAdapter implements RectInterface
{
	Triangle1 triangle;
	public TriangleAdapter(Triangle1 t)
	{
		this.triangle = t;
	}
	@Override
	public void aboutRectangle() {
		triangle.aboutTriangle();

	}
	@Override
	public double calculateAreaOfRectangle() {
		return triangle.calculateAreaOfTriangle();
	}

}


class ModifiedAdapterPattern2 {
	public static void main(String[] args) {
		System.out.println("***Adapter Pattern Modified Demo***\n");
		Rectangle1 rectangle = new Rectangle1(20, 10);
		System.out.println("Area of Rectangle is :  "+ rectangle.calculateAreaOfRectangle()+" Square unit.");
		Triangle1 triangle = new Triangle1(10,5);
		System.out.println("Area of Triangle is : "+triangle.calculateAreaOfTriangle()+ " Square unit.");
		RectInterface adapter = new TriangleAdapter(triangle);
		//Passing a Triangle instead of a Rectangle
		System.out.println("Area of Triangle using the triangle adapter is : "+getArea(adapter)+" Square unit.");

		//Some Additional code (Optional) to show the power of adapter pattern
		List<RectInterface> rectangleObjects=new ArrayList<RectInterface>();
		rectangleObjects.add(rectangle);
		//rectangleObjects.add(triangle);//Error
		rectangleObjects.add(adapter);//Ok
		System.out.println("");
		System.out.println("*****Current objects in the system are:******");
		for(RectInterface rectObjects:rectangleObjects)
		{
			rectObjects.aboutRectangle();
		}	
	}
	/*getArea(RectInterface r) method  does not know that through TriangleAdapter , 
    it is getting a Triangle  object instead of a Rectangle object*/
	static double getArea(RectInterface r)
	{
		//r.aboutRectangle();
		return r.calculateAreaOfRectangle();
	}
}
