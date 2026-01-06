package com.codegnan.dto;


public class Booking {

	private String eventid;
	private String name;
	private String destination;
	private String datetime;
	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Booking(String eventid, String name, String destination, String datetime) {
		super();
		this.eventid = eventid;
		this.name = name;
		this.destination = destination;
		this.datetime = datetime;
	}
	
	public String getEventid() {
		return eventid;
	}
	public void setEventid(String eventid) {
		this.eventid = eventid;
	}
	public String getTitle() {
		return name;
	}
	public void setTitle(String name) {
		this.name = name;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getStatus() {
		return datetime;
	}
	public void setStatus(String datetime) {
		this.datetime = datetime;
	}
	
}
