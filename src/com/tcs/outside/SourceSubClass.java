package com.tcs.outside;

import com.tcs.main.Source;//as the Source class is present in other package, to use that particular class from that package we can import it.

public class SourceSubClass extends Source{
	
	public SourceSubClass() {
		//b=10;---this will throw an error as the variable int b is default and hence accessible only within that package itself
		c=20;
		d=30;
	
		
		
		
		
	}

}
