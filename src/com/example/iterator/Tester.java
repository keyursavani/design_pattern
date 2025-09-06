package com.example.iterator;

public class Tester {

	public static void main(String[] args) {
		
		
		UserManagement userManagement  = new UserManagement();
		
		userManagement.addUser(new User("Keyur", "001"));
		userManagement.addUser(new User("Dharmil", "002"));
		userManagement.addUser(new User("Akshar", "003"));
		
		MyIterator myIterator = userManagement.getIterator();
		
		while(myIterator.hasNext()) {
			System.out.println(myIterator.next().getName());
		}

	}

}
