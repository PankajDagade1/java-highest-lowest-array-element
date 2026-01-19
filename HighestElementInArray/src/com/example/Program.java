package com.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Optional;

public class Program {
	
	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5};
		
		
	  Optional<Integer> optInt1 = Arrays.stream(arr)
		      .boxed()
		      .sorted(Collections.reverseOrder())
		      .findFirst();
	  
	  System.out.println("Highest Elemenet : "+optInt1.get());
		
		// First Lowest element
	  Optional<Integer> optInt = Arrays.stream(arr)
		.boxed()
		  .sorted()
		  .findFirst();
	  
	  System.out.println("Lowestr Element : "+optInt.get());
	}

}
