package com.tcs.training.testShapes;

public class Rectangle implements Shape {
	
	private double length;
	private double breadth;
	
	public Rectangle(double length, double breadth) {
		this.length=length;
		this.breadth=breadth;
		
	}
	
	
	@Override
	public void draw(int x,int y,int width,int height) {
		System.out.println("Drawing Rectangle at("+x+y+")with width ");
	}
	
	@Override 
	public double area() {
		return length*breadth;
	}
	
	@Override 
	public double perimeter() {
		return 2*(length*breadth);
	}
	
	@Override
	 public String shapeName() {
		return Class.class.getSimpleName();
	}
	

}
