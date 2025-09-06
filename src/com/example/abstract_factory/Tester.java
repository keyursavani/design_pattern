package com.example.abstract_factory;

public class Tester {
  
	public static void main(String [] args) {
		
	 Employee employee = EmployeeFactory.getemployee(new AndroidDevFactory());
	 System.out.println(employee.name());
	 
	 Employee employee1 = EmployeeFactory.getemployee(new WebDevFactory());
	 System.out.println(employee1.name());
	}
}
