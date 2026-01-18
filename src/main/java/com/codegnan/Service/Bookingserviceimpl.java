package com.codegnan.Service;

import java.util.List;

import com.codegnan.dao.BookingDao;
import com.codegnan.dao.BookingDaoImpl;
import com.codegnan.model.Booking;

public class Bookingserviceimpl implements Bookingservice {
private BookingDao emp=new BookingDaoImpl();

	@Override
	public void add(Object obj) {
		emp.save(obj);	
	}
	
	@Override
	public Booking getById1(String id)  {
		return emp.findById1(id);
	}

	@Override
	public List<Booking> getAll() {
		return emp.findAll();
	}

	@Override
	public void update(Booking booking1) {
		emp.modifyrecord(booking1);
	}

	@Override
	public void delete(String id)  {
		emp.removerecord(id);
	}

}
