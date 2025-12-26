package com.tcs.Strings;

public class TestStringBuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       StringBuffer buf=new StringBuffer("Welcome to Java");
 System.out.println("Length : "+buf.length());//15
 System.out.println("Capacity : "+buf.capacity());//31

		buf.append("2025 Edition");
		 System.out.println("Length : "+buf.length());//27
		 System.out.println("Capacity : "+buf.capacity());//31		
		 
		 buf.insert(11, "25th ");
		 System.out.println("Length : "+buf.length());//32
		 System.out.println("Capacity : "+buf.capacity());	//64		
	
		 buf.setLength(80);//to set the length of a string
		 buf.insert(11, "26th ");
		 System.out.println("Length : "+buf.length());//32
		 System.out.println("Capacity : "+buf.capacity());	
		 System.out.println(buf);
		 
		 StringBuffer sb=new StringBuffer("Today is Friday");
		 
		 sb.replace(sb.indexOf("F"), sb.length(), "Wednesday");
		 System.out.println(sb);//results as "Today is Wednesday"
		 //or we can use below way
		 sb.replace(9, 18, "Friday");//considering startIndexof word, end index of the word, new word
		 System.out.println(sb);
		 
		 
		 
		 StringBuffer sb2=new StringBuffer("Tata Consumer Service");
		 sb2.replace(sb2.indexOf("C"), sb2.indexOf("S")-1, "Consultancy");
		 System.out.println(sb2);	//results as "Tata Consultancy Service"	
		 //note: if the word have 2same characters in a string the by using replace it will replace the word with new word by replacing it from 1st occurance of that char
		 
		 
		 
		 sb2.append(" Bangalore");
		 System.out.println(sb2); 
		 
		 StringBuffer sb3=new StringBuffer("Today is not Friday");
		 sb3.delete(sb3.indexOf("n"), sb3.indexOf("t")+1);
		 System.out.println(sb3);
		 
		 StringBuffer sb4=new StringBuffer("Helloo");
		 sb4.deleteCharAt(sb4.indexOf("o"));
		 System.out.println(sb4);
		 
		 
		 
		 StringBuffer sb5=new StringBuffer("johndoc.ny@yahoo.com");
		 String s=sb5.substring(sb5.indexOf("@")+1);
		 System.out.println(s);
		 
		 StringBuffer sb6=new StringBuffer(s);
		 System.out.println(sb6.substring(sb6.indexOf(".")+1));
	  
		 
		 
		 StringBuffer sb7=new StringBuffer("Tata");
		 sb6.insert(sb7.append(" ").length(), new String("Consultancy Services"));//appends one space after the last char of string then adds the new word to existing word
		 System.out.println(sb7); 
		 
		 StringBuffer sb8=new StringBuffer("same");
		 StringBuffer sb9=new StringBuffer("same");
		 boolean same=sb8.equals(sb9);//it results as False as equals() method functions as == operator
		 System.out.println(same);
	}

}
