package com.example.iterator;

import java.util.ArrayList;
import java.util.List;

public class UserManagement {

	private List<User> userList = new ArrayList<User>();
	
	public void addUser(User user) {
		this.userList.add(user);
	}
	
	public User getUser(int index) {
		return this.userList.get(index);
	}
	
	public MyIterator getIterator() {
		return new MyIteratorImpl(userList);
	}
}
