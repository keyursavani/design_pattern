package com.example.abstract_factory;

public class WebDeveloper implements Employee {

	@Override
	public int salary() {
		System.out.println("Getting web developer salary");
		return 55000;
	}

	@Override
	public String name() {
		System.out.println("Getting web developer name");
		return "Web Developer";
	}

}
