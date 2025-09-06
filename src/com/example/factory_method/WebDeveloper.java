package com.example.factory_method;

public class WebDeveloper implements Employee {

	@Override
	public int salary() {
		System.out.println("Getting android developer salary");
		return 49000;
	}

}
