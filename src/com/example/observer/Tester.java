package com.example.observer;

public class Tester {

	public static void main(String [] args) {
		YoutubeChannel youtubeChannel = new YoutubeChannel();
		
		Subscriber subscriber = new Subscriber();
		
		youtubeChannel.subscribe(subscriber);
		
		youtubeChannel.notifyChanges();
	}
}
