package com.tcs.training.exceptions;

/*this below program will not results anything and also not throws any exceptions
 * public class TestExceptions { static Exception method() { return new
 * RuntimeException("gone"); }
 * 
 * public static void main(String[] args) { // TODO Auto-generated method stub
 * 
 * 
 * method(); }
 * 
 * }
 */

/*below prg will executes abruptly and throws an arithmetic exception as 10 is not divided by zero, hence we can use try-catch block
public class TestExceptions {
	 public static void main(String[] args) {
	int a=10,b=0;
	System.out.println("Before exception");
	int c=a/b;
	System.out.println("After exception");	
	System.out.println("Result : "+c);
	 }
}*/

//this program will executes gracefully as we have used try-catch blk to handle exception
/*public class TestExceptions {
	 public static void main(String[] args) {
	int a=10,b=0;
	System.out.println("Before exception");
	try {
	int c=a/b;
	System.out.println("Result : "+c);
	}catch(ArithmeticException e) {
		System.out.println("inside catch block");	
		System.out.println("Exception message: "+e.getMessage());
		System.out.println("Exception toString(): "+e.toString());
		System.out.println("Stack Trace: ");
		e.printStackTrace();
	}
	System.out.println("After exception");
	 }
	 }*/

/*executes successfully and results as
 * Before exception 
 * After exception


public class TestExceptions {
	 public static void main(String[] args) {
	int a=10,b=0;
	System.out.println("Before exception");
	try {
	int c=0;
	if(b >0 && (c=a/b) >= 0)
	System.out.println("Result : "+c);
	}catch(ArithmeticException e) {
		System.out.println("inside catch block");	
		System.out.println("Exception message: "+e.getMessage());
		System.out.println("Exception toString(): "+e.toString());
		System.out.println("Stack Trace: ");
		e.printStackTrace();
	}
	System.out.println("After exception");
	 }
	 } */

/* will get indexOutOfBoundException as the catch block is not applicable to that scope
public class TestExceptions {
	 public static void main(String[] args) {
		int a=Integer.parseInt(args[0]) ;
		int b=Integer.parseInt(args[2]) ;
		System.out.println("Before exception");
		try {
		int c=0;
		if(b >0 && (c=a/b) >= 0)
		System.out.println("Result : "+c);
		}catch(ArithmeticException e) {
			System.out.println("inside catch block");	
			System.out.println("Exception message: "+e.getMessage());
			System.out.println("Exception toString(): "+e.toString());
			System.out.println("Stack Trace: ");
			e.printStackTrace();
		}
		System.out.println("After exception");
		 }
		 }*/

/* prg will executes gracefully, it will prints Before Execution then prints an exception and then prints After exception.
public class TestExceptions {
	 public static void main(String[] args) {
			System.out.println("Before exception");
			try {
		int a=Integer.parseInt(args[0]) ;
		int b=Integer.parseInt(args[2]) ;
	
		int c=0;
		if(b >0 && (c=a/b) >= 0)
		System.out.println("Result : "+c);
		}catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
		
		catch(ArithmeticException e) {
			System.out.println("inside catch block");	
			System.out.println("Exception message: "+e.getMessage());
			System.out.println("Exception toString(): "+e.toString());
			System.out.println("Stack Trace: ");
			e.printStackTrace();
		}
		System.out.println("After exception");
		 }
		 }*/

/*example for try-catch blk inside try block
  public class TestExceptions {

	 public static void main(String[] args) {
			System.out.println("Before exception");
			try {
		int a=Integer.parseInt(args[0]) ;
		int b=Integer.parseInt(args[2]) ;
	
		int c=0;
		if(b >0 && (c=a/b) >= 0)
		System.out.println("Result : "+c);
		}catch(ArrayIndexOutOfBoundsException e) {
			try {
				throw new RuntimeException("Unable to handle") ;
			}catch(RuntimeException re){
			re.printStackTrace();
		}
		
		}catch(ArithmeticException e) {
			System.out.println("inside catch block");	
			System.out.println("Exception message: "+e.getMessage());
			System.out.println("Exception toString(): "+e.toString());
			System.out.println("Stack Trace: ");
			e.printStackTrace();
		}
		System.out.println("After exception");
		 }
		 } */

/*program with try-catch and finally block
public class TestExceptions {

	 public static void main(String[] args) {
			System.out.println("Before exception");
			try {
		int a=Integer.parseInt(args[0]) ;
		int b=Integer.parseInt(args[2]) ;
	
		int c=0;
		if(b >0 && (c=a/b) >= 0)
		System.out.println("Result : "+c);
		}catch(ArrayIndexOutOfBoundsException e) {
			try {
				throw new RuntimeException("Unable to handle") ;
			}catch(RuntimeException re){
			re.printStackTrace();
		}
		
		}catch(ArithmeticException e) {
			System.out.println("inside catch block");	
			System.out.println("Exception message: "+e.getMessage());
			System.out.println("Exception toString(): "+e.toString());
			System.out.println("Stack Trace: ");
			e.printStackTrace();
		}finally {
		System.out.println("inside finally block");
		}
			System.out.println("After exception");
		 }
		 }*/

/*using System.exit(0) in block will terminates the JVM and stops the program execution suddenly
public class TestExceptions {

	 public static void main(String[] args) {
			System.out.println("Before exception");
			try {
				System.exit(0);
		int a=Integer.parseInt(args[0]) ;
		int b=Integer.parseInt(args[2]) ;
	
		int c=0;
		if(b >0 && (c=a/b) >= 0)
		System.out.println("Result : "+c);
		}catch(ArrayIndexOutOfBoundsException e) {
			try {
				throw new RuntimeException("Unable to handle") ;
			}catch(RuntimeException re){
			re.printStackTrace();
		}
		
		}catch(ArithmeticException e) {
			System.out.println("inside catch block");	
			System.out.println("Exception message: "+e.getMessage());
			System.out.println("Exception toString(): "+e.toString());
			System.out.println("Stack Trace: ");
			e.printStackTrace();
		}finally {
		System.out.println("inside finally block");
		}
			System.out.println("After exception");
		 }
		 }*/


public class TestExceptions {
static void m() {
	System.out.println("m()");
}

static void m1() {
	System.out.println("m1()");
	m();
}
static void m2() {
	System.out.println("m2()");
	m1();
}

/*below code doesnt executes as we have included Throwable class in the first catch blk itself
 * that is when we include Throwable class then by defauly it will includes all the remaining underlying exceptions in it.
 * hence no need to call remaining exceptions again in the code
 
public static void main(String[] args) {
	System.out.println("from main()");
	try {
	m2();
	}catch(Throwable e) {
	
	}catch(Exception e) {
		
	}catch(RuntimeException e){
		
	}catch(ArithmeticException e) {
		
	}
		finally {
		System.out.println("from finally");	
	}
}
}*/

/*above issue can be resolved by altering it as like below
that is firstly it will checks particular exception in ArithmeticException class, 
if not found then it will search in RuntimeException class , 
if it not found again then it will search in Exception class,
if it not found there also then it will checks in Throwable class.*/
public static void main(String[] args) {
	System.out.println("from main()");
	try {
	m2();
	}catch(ArithmeticException e) {
		
	}catch(RuntimeException e){
		
	}catch(Exception e) {
		
	}catch(Throwable e) {
	
	}
		finally {
		System.out.println("from finally");	
	}
}
}








