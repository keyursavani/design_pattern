package com.example.singleton;

// this is lazy way of object creation
// when for the first time getObject method call at that time object is created

public class SingletonOne {

	private SingletonOne() {
	}

	private static SingletonOne obj;

	public static SingletonOne getObject() {

		if (obj == null) {

			synchronized (SingletonOne.class) {
				if (obj == null) {

					obj = new SingletonOne();
				}
			}
		}
		return obj;
	}

}
