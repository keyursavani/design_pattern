package com.example.observer;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel implements Subject {
	
	List<Observer> subscribers = new ArrayList<>();

	@Override
	public void subscribe(Observer observer) {
		this.subscribers.add(observer);
	}

	@Override
	public void unsubscribe(Observer observer) {
		this.subscribers.remove(observer);
		
	}

	@Override
	public void notifyChanges() {
		
		for(Observer ob : subscribers) {
			ob.notified();
		}
		
	}

}
