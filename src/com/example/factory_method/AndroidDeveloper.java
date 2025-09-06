package com.example.factory_method;

public class AndroidDeveloper implements Employee {

	@Override
	public int salary() {
		System.out.println("Getting android developer salary");
		return 50000;
	}

}
