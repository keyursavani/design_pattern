package com.example.factory_method;

public class EmployeeFactory {
	
	// also know as a factory method design pattern
	
	// advantages
	// focus on creating object for interface rather then implementation
	// loose coupling more robust code
	
	public static Employee getEmployee(String empTye) {
		if(empTye.trim().equalsIgnoreCase("Android Developer")) {
			return new AndroidDeveloper();
		}
		else if(empTye.trim().equalsIgnoreCase("Web Developer")) {
			return new WebDeveloper();
		}
		else {
			return null;
		}
	}

}
