package com.tcs.Strings;

//even though if we not import java.lang.String package but still it is not throwing an error as that String package is default.
public class TestStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str=new String("Hola");
		System.out.println("Length of a String is: " +str.length());
		
		String str1=new String(str);
		
		char[] chars= {'a','p','p','l','e'};
		
		String str2=new String(chars);
		System.out.println(str2);
		
		byte[] bytes= {65,70,66,72,70};
		
		String str3=new String(bytes);
		System.out.println(str3);//output-----AFBHF
		
		String str4=new String(bytes,2,3);//it will prints char of that bytes from the range 2 then will gives next 3characters.
		System.out.println(str4);	//output-----BHF	
		
		String str5=new String("$6hgb4_t8#ghhgfhjgb");
		String str6=new String(str5);
		
		boolean result=str5==str6;//compares memory location of objects,as these String objects not points to the same memory location in the heap or string pool.
		System.out.println("memory location compared result is:"+result);	//hence Result is false
		
		result=str5.equals(str6);//Compares the content (value) of two strings.Returns true if contents of both Strings are same/if it contains same sequence of characters 
		System.out.println("contents compared result is:"+result);		//as str6 accessing same contents of str5,hence Result is true		
		
	System.out.println("index value of # in given string is:"+str5.indexOf('#'));//checks for position of that #char in string5 and starts counting from index 0//result is 8
	
	System.out.println(str5.substring(2,7));//returns substring of string5, start index is 2, end index is 6(that is 7-1)
	
	System.out.println(str5.substring(str5.indexOf('#')));//it will prints the char from first occurance of # to till end from the str5
		
	String str7=new String("   Hello Welcome    ");
	System.out.println(str7);	
	System.out.println(str7.length());
	
	str7=str7.strip();//removes leading and trailing spaces from the given string//works same as the trim() method for string
	System.out.println(str7);
	System.out.println(str7.length());
	
	
	System.out.println("Is the str7 empty:"+str7.isEmpty());//Returns true if, and only if, length of a string is 0.
	
	System.out.println("Is the str7 blank:"+str7.isBlank());//Returns true if the string is empty or contains only white space
	
	System.out.println("the result after comparing strings are:"+str7.compareTo(str5));//checks the lexicographical value(dictionary/AsCII value) of all the characters of both Strings returns the 0: If both strings are equal.
	//Negative Value: If the calling string is lexicographically less than the compared string.
	//Positive Value: If the calling string is lexicographically greater than the compared string.
	
	String s5="Mapple";
	String s6="Apple";
	System.out.println("the result after comparing strings are:"+s5.compareTo(s6));	//checks ascii value of M with ascii value of A then subtract those values(that is ascii value of M is 77,ascii value of A is 65 hence it does 77-65 the result will be 12).
	
	
	String s7="Apply";
	String s8="Apple";
	System.out.println("the result after comparing strings are:"+s7.compareTo(s8));	//checks ascii value of A from s7 with ascii value of A in s8, as both are same then it compares next value of s7 with next value of s8,continues then when it finds the mismatch between char of s7&s8 then subtract those characters ascii values.
	
	
	String s3=new String("Are you slee,ping Brother John");
	
	String[] words=s3.split(" ");// words after space will get split
	for(String s:words) {
		System.out.println("each String/word after space is:"+s);
	}
	
	
	String[] words1=s3.split(",");// words after comma will get splits
	for(String s1:words1) {
		System.out.println("each String/word after comma is:"+s1);
	}
	
	char c=str5.charAt(str5.indexOf('_'));
	System.out.println(c);
	int i=0;
	for(;i<str5.length();) {
		char at=str5.charAt(i);
		System.out.println("char at"+i+"is"+at);
		i++;
	}
	
	
	}

}
