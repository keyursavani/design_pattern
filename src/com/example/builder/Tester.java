package com.example.builder;

import com.example.builder.User.UserBuilder;

public class Tester {
   public static void main(String [] args) {
	   
	   
	   User user = new User.UserBuilder().setUserId("01").setUserName("Keyur").setEmailId("keyur@gmail.com").build();
       System.out.println(user.toString());  
       
       User user1 =  User.UserBuilder.builder().setUserId("02").setUserName("Savani").setEmailId("savani@gmail.com").build();
       System.out.println(user1.toString());
       
   }
}
