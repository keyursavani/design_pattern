package com.example.singleton;

// Eager way of object creation
// At the application starting time object is created

public class SingletonTwo {
  
	private SingletonTwo() {}
	
	private static SingletonTwo obj = new SingletonTwo();
	
	public static SingletonTwo getObject() {
		return obj;
	}
}
