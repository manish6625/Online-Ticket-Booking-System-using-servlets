package com.codegnan.Service;

import java.util.List;

import com.codegnan.dao.BookingDao;
import com.codegnan.dao.BookingDaoImpl;
import com.codegnan.dto.Booking;

public class Bookingserviceimpl implements Bookingservice {
BookingDao emp=new BookingDaoImpl();

	@Override
	public String add(Object obj) {
		return emp.save(obj);	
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
	public String update(Booking booking1) {
		return emp.modifyrecord(booking1);
	}

	@Override
	public String delete(String id)  {
		return emp.removerecord(id);
	}

}
