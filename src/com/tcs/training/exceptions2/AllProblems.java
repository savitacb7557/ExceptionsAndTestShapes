package com.tcs.training.exceptions2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class AllProblems {

	
	static void m() throws ArithmeticException{
		System.out.println("m()");
		throw new ArithmeticException("from m()");
	}
	
	static void m1(){
		//this line throws an exception at the compile time itself hence it is checked Exception, to handle it we can use try-catch block
		try {
		FileInputStream Fis = new FileInputStream("abc.txt");
		System.out.println("m1()");
		}catch(FileNotFoundException e) {
		e.printStackTrace();
	}
		System.out.println("m1() exited normally");
	}
	
	
	
	
	//another way to handle exception by using throws clause
	static void m2() throws FileNotFoundException{
		System.out.println("m2()");	
		FileInputStream Fis = new FileInputStream("abc.txt");

		System.out.println("m2() exited normally");
	}
	
	static void m3() throws FileNotFoundException{
		System.out.println("m3()");	
		FileInputStream Fis = null;
		try{
			Fis=new FileInputStream("abc.txt");
		}catch(FileNotFoundException e) {
			if(Fis == null)
				throw new FileNotFoundException("File not found in m3()");
		}

		System.out.println("m2() exited normally");
	}


	public static void main(String[] args) throws FileNotFoundException {
		//m();
		m1();
		
		try {
			m2();
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		m2();
		System.out.println("Exiting main()");
		
	}
}
