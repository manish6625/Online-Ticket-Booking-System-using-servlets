package com.codegnan.Service;

import java.util.List;

import com.codegnan.dto.Booking;

public interface Bookingservice {

	public String add(Object obj);//create or save event objects
	//search the booking by id
	public Booking  getById1(String id);

	public List<Booking> getAll();// show all events
		//update the event through id
	public String update(Booking booking1);
	//delete the event using id
	public String delete(String id);
}
