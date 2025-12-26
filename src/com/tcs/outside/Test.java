package com.tcs.outside;

import com.tcs.main.Source;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//we cant access protected variable here as it is present outside of the package and not extended the source class
		//to access this type of protected variable we have to create an obj of subclass then access it by using that object.
		
		SourceSubClass obj=new SourceSubClass();
		//obj.c=30;
		//obj.d=40;
		
		Source s=new Source();
		s.d=35;
		//d=50;
		
		
		
		
		
		
		

	}

}
