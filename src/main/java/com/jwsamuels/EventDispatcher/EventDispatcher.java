package com.jwsamuels.EventDispatcher;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
import java.util.Vector;

public class EventDispatcher {
	private HashMap<String, Vector<Observer>> eventCollection;
	public EventDispatcher() {
		eventCollection = new HashMap<String,Vector<Observer>>();
	}
	
	public void AddObserverToEvent(String eventName, Observer newObserver) {
		Collection<Observer> eventList = FetchEventList(eventName);	
		eventList.add(newObserver);
		eventCollection.put(eventName, (Vector<Observer>) eventList);
	}
	
	public Set<String> GetEventsList(){
		return eventCollection.keySet();
	}
	
	public void RemoveObserver(String eventName, Observer oldObserver) {
		Collection<Observer> eventList = FetchEventList(eventName);	
		eventList.remove(oldObserver);
	}
	
	public void Notify(String eventName) {
		Collection<Observer> eventList = FetchEventList(eventName);	
		for(Observer observer : eventList) {
			observer.BeNotified();
		}
	}
	
	private Collection<Observer> FetchEventList(String eventName){
		Collection<Observer> eventList = eventCollection.get(eventName);
		if(eventList == null) {
			eventList = new Vector<Observer>();
		}
		return eventList;
	}
	
}
