package com.tcs.training.exceptions2;

public class TestMyException {
	
	//checked exception logic
	public static void main(String[] args) throws MyCheckedException{

		throw new MyCheckedException("not available--");

}
	
	/*unchecked exception logic
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		MyException ex = new MyException("cannot process request");
		throw ex;
	    }catch(MyException e) {
	    	System.err.println(e.getMessage());
	    	e.printStackTrace();
	    }

}*/
}
