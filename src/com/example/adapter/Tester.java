package com.example.adapter;

public class Tester {

	public static void main(String [] args) {
		
		AppleCharger appleCharger = new AppleChargerImpl();
		
		Iphone iphone = new Iphone(appleCharger);
		
		iphone.chargeIphone();
		
		AppleCharger appleCharger2 = new AdapterCharger(new AndroidChargerImpl());
		
		Iphone iphone2 = new Iphone(appleCharger2);
		
		iphone2.chargeIphone();
	}
}
