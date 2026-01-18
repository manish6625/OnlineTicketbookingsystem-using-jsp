package com.codegnan.dao;

import java.util.List;

import com.codegnan.model.Booking;

public interface BookingDao {
	public void save(Object obj);// create or save event objects
	// search the booking by id

	public Booking findById1(String eventid);

	public List<Booking> findAll();// show all events
	// update the event through id

	public void modifyrecord(Booking booking1);

	// delete the event using id
	public void removerecord(String eventid);

}
