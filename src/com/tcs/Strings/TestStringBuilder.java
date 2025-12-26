package com.tcs.Strings;

public class TestStringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       StringBuilder buf=new StringBuilder("Welcome to Java");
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
		 
		 StringBuilder sb=new StringBuilder("Today is Friday");
		 
		 sb.replace(sb.indexOf("F"), sb.length(), "Wednesday");
		 System.out.println(sb);//results as "Today is Wednesday"
		 //or we can use below way
		 sb.replace(9, 18, "Friday");//considering startIndexof word, end index of the word, new word
		 System.out.println(sb);
		 
		 
		 
		 StringBuilder sb2=new StringBuilder("Tata Consumer Service");
		 sb2.replace(sb2.indexOf("C"), sb2.indexOf("S")-1, "Consultancy");
		 System.out.println(sb2);	//results as "Tata Consultancy Service"	
		 //note: if the word have 2same characters in a string the by using replace it will replace the word with new word by replacing it from 1st occurance of that char
		 
		 
		 
		 sb2.append(" Bangalore");
		 System.out.println(sb2); 
		 
		 StringBuilder sb3=new StringBuilder("Today is not Friday");
		 sb3.delete(sb3.indexOf("n"), sb3.indexOf("t")+1);
		 System.out.println(sb3);
		 
		 StringBuilder sb4=new StringBuilder("Helloo");
		 sb4.deleteCharAt(sb4.indexOf("o"));
		 System.out.println(sb4);
		 
		 
		 
		 StringBuilder sb5=new StringBuilder("johndoc.ny@yahoo.com");
		 String s=sb5.substring(sb5.indexOf("@")+1);
		 System.out.println(s);
		 
		 StringBuilder sb6=new StringBuilder(s);
		 System.out.println(sb6.substring(sb6.indexOf(".")+1));
	  
		 
		 
		 StringBuilder sb7=new StringBuilder("Tata");
		 sb6.insert(sb7.append(" ").length(), new String("Consultancy Services"));//appends one space after the last char of string then adds the new word to existing word
		 System.out.println(sb7); 
		 
		 StringBuilder sb8=new StringBuilder("same");
		 StringBuilder sb9=new StringBuilder("same");
		 boolean same=sb8.equals(sb9);//it results as False as equals() method functions as == operator
		 System.out.println(same);
		 
		 
		 boolean palindrome = new StringBuilder("madam").reverse().toString().equals("madam");//here toString will converts the value from StringBuilder to String literal
		 System.out.println(palindrome);
		 
	}

}
