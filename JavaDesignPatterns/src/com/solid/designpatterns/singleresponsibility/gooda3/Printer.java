package com.solid.designpatterns.singleresponsibility.gooda3;

public class Printer {
	
	public void print(Printable printable) {
		System.out.println(printable.getContent());
	}

}
