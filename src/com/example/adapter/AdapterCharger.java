package com.example.adapter;

public class AdapterCharger implements AppleCharger {
	
	private AndroidCharger androidCharger;
	
	public AdapterCharger(AndroidCharger androidCharger) {
		this.androidCharger = androidCharger;
	}

	@Override
	public void chargePhone() {
		androidCharger.chargePhone();
		System.out.println("From Adapter");
	}

}
