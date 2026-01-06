package com.codegnan.dao;

import java.util.List;

import com.codegnan.dto.Booking;

public interface BookingDao {
	public String save(Object obj);// create or save event objects
	// search the booking by id

	public Booking findById1(String eventid);

	public List<Booking> findAll();// show all events
	// update the event through id

	public String modifyrecord(Booking booking1);

	// delete the event using id
	String removerecord(String eventid);

}
