package com.tcs.Strings;

public class TestStrings2 {

	public static void main(String[] args) {
		
		
		String str=new String("Hello world");
		System.out.println(str.hashCode());
		String str2=str.replace("World","Java");
		System.out.println(str2.hashCode());		
		
		System.out.println(str);
		System.out.println(str2);
		
		System.out.println("Java25".length());
		//or we can display the length of string like below
		
		String s="Hello";
		System.out.println(s.length());
		
		
		String s1="Hello";
		String s2="Hello";
		boolean result=s1==s2;
		System.out.println("Result by using == is : "+result);

		result =s1.equals(s2);
		System.out.println("Result by using equal() method is: "+result);
		
		
		//when we create a string with new keyword then new object will get create for that string 
		String s3=new String("Welcome");
		String s4=new String("Welcome");	
		result=s3==s4;
		System.out.println("Result by using == is : "+result);//hence result is false as both the string have there own new objects now

		result =s3.equals(s4);
		System.out.println("Result by using equal() method is: "+result);	
		
		result=s1==s3;
		System.out.println(result);//this will results as false as we are comparing string literal with string object
		
		//to make it as true we have to add the intern method to the string instance/object that is,
		  /*  String s3=new String("Welcome").intern();
		    System.out.println(result);*///this will results as true
		
		StringBuffer buf=new StringBuffer(new String("hello"));
		
		
		
		String hour="morning";
		
		switch(hour) {
		case "morning":
			System.out.println("Good morning");	
			break;
		case "afternoon":
			System.out.println("Good afternoon");
			break;
		case "evening":
			System.out.println("Good evening");
			break;
		}
		
		
		

	}

}
