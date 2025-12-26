package com.tcs.training.testShapes;

public class TestShapess {
	/*
	 * public static void method(Rectangle r) { System.out.println("Rectangle"); }
	 * 
	 * public static void method(Shape s) { System.out.println("Shape"); }
	 * 
	 * public static void method(Drawable d) { System.out.println("Drawable"); }
	 * 
	 * public static void method(Object obj) { System.out.println("Object"); }
	 */
	// here objetc is widest->Drawable->Shape->Rectangle

	public static void main(String[] args) {
		
		/*
		 * Drawable d=new Rectangle(4,5); method(d);
		 * 
		 * Shape s=new Rectangle(4,5); method(s);
		 * 
		 * Drawable dr=new Rectangle(4,5); method(dr);
		 * 
		 * Rectangle r=new Rectangle(4,5); method(r);
		 */
				

		/*
		 * Rectangle rect = new Rectangle(5,10); Object obj= new Object(); boolean
		 * result=rect==obj;
		 */

		
		  Object obj= new Rectangle(2,4);
		  
		  Rectangle r= (Rectangle)obj;//down casting(Rectangle is an instance of shape)
		  
		  /*downcasting is used when we want to access specific methods/fields that are
		  defined in subclass but not available in the superclass*/
		  
		  
		  System.out.println("first: "+r.area());
		  
		  
		  Drawable d= new Rectangle(2,4); d.draw(0,0,2,4);
		  
		  
		  Rectangle rect= (Rectangle)d;//down casting rect.draw(1, 1, 2, 3);
		  rect.area();
		  
		  
		  /*
		  Rectangle rect2 = new Rectangle(6,8); if(rect2 InstanceOf Drawable) {
		  Drawable drawable2 =(Drawable)rect2; }*/
		  
		  
		  
		  
		  Shape s1=new Rectangle(5,7); Rectangle rect1= (Rectangle)s1;//down casting
		  rect1.draw(2, 2, 5, 7);
		  
		  
		  Shape s = new Rectangle(4,6); s.draw(0,0,4,6);
		  System.out.println("Shape: "+s.shapeName());
		  System.out.println("Area: "+s.area());
		  System.out.println("Perimeter: "+s.perimeter());
		  
		  
		  
		  Rectangle rectangle = new Rectangle(10,5); rectangle.draw(0,0,10,5);
		  System.out.println("Shape: "+rectangle.shapeName());
		  System.out.println("Area: "+rectangle.area());
		  System.out.println("Perimeter: "+rectangle.perimeter());
		 

	}

}

