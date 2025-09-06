package com.example.abstract_factory;

public class EmployeeFactory {

	public static Employee getemployee(EmployeeAbstractFactory factory) {
		return factory.createEmployee();
	};
}
