package com.tcs.Strings;

public class TestWrappers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//autoboxing
		int i=new Integer(1);//depricated
		//hence we can box it as like below
		int x=10;
		Integer y=x;
		
		
		Integer m=new Integer(11);
		int n=m;
		
		String s=1+"";
		
		Integer p2=Integer.valueOf(s);//String to wrapper
		String sp2=p2.toString();//wrapper to String
		
		//parseInt()--- to convert String into a primitive int.Use parseInt() when you only need the primitive integer value for calculations or comparisons
		int number = Integer.parseInt("123");
		System.out.println(number + 10); // Output: 133
		
		
		
		 //valueOf() ---Converts a String into an Integer object (wrapper class)  Use valueOf() when you need an Integer object, such as when working with collections (e.g., ArrayList<Integer>) 		 
		 Integer z = Integer.valueOf("123");
		 System.out.println(z.toString()); // Output: "123"
		

	}

}
