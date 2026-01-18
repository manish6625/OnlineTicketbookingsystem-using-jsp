package com.codegnan.Service;

import java.util.List;

import com.codegnan.model.Booking;

public interface Bookingservice {

	public void add(Object obj);//create or save event objects
	//search the booking by id
	public Booking  getById1(String id);

	public List<Booking> getAll();// show all events
		//update the event through id
	public void update(Booking booking1);
	//delete the event using id
	public void delete(String id);
}
