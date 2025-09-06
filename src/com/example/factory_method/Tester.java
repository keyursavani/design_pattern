package com.example.factory_method;

public class Tester {
 public static void main(String[] args) {
	 
	 Employee employe = EmployeeFactory.getEmployee("Android Developer");
	 System.out.println(employe.salary());
	 
	 Employee employee1 = EmployeeFactory.getEmployee("Web Developer");
	 System.out.println(employee1.salary());
 }
}
