package com.example.prototype;

public class Tester {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		
		NetworkConnection nc = new NetworkConnection();
		nc.setIp("192.168.4.4");
		nc.loadVeryImportantData();
		System.out.println(nc);
		
		try {
			NetworkConnection nc1 = (NetworkConnection) nc.clone();
			
			nc.getDomains().remove(0);
			System.out.println(nc);
			System.out.println(nc1);
			
		}catch(CloneNotSupportedException e) {
			e.printStackTrace();
		}

	}

}
