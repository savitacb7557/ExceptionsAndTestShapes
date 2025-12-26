package com.tcs.main;

public class SourceSubClass extends Source{
	
	public SourceSubClass() {
		//a=5;---this will throws an error as the variable int a is private and accessible only within that particular class and we cant access it outside of that class
		b=10;
		c=20;
		d=30;
	}

}
