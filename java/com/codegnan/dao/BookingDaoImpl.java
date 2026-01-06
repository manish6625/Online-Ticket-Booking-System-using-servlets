package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.dto.Booking;
import com.codegnan.factory.ConnectionFactory;

public class BookingDaoImpl implements BookingDao {

	@Override
	public String save(Object obj) {
		String status = "failure";
		String sql = "insert into booking values(?,?,?,?)";
		try {
			if (findById1(((Booking) obj).getEventid()) == null) {

				try (Connection con = ConnectionFactory.getConnection();
						PreparedStatement pst = con.prepareStatement(sql)) {
					pst.setString(1,  ((Booking) obj).getEventid());
					pst.setString(2,  ((Booking) obj).getTitle());
					pst.setString(3, ((Booking) obj).getDestination());
					pst.setString(4,  ((Booking) obj).getStatus());
					if (pst.executeUpdate() == 1) {
						status = "success";
					}
				}
			} else {
				status = "existed";

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	
	@Override
	public Booking findById1(String eventid){
		Booking booking=null;
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement pst=con.prepareStatement("select * from booking where eventid=?")){
			pst.setString(1, eventid);
			try(ResultSet rs=pst.executeQuery()){
			if(rs.next()) {
				booking=new Booking();
				booking.setEventid(rs.getString("eventid"));
				booking.setTitle(rs.getString("name"));
				booking.setDestination(rs.getString("destination"));
				booking.setStatus(rs.getString("datetime"));

			}
			}
		}
		catch(Exception e)
	{
			e.printStackTrace();
	}
		return booking;
	}



	@Override
	public List<Booking> findAll() {
		List<Booking> list = new ArrayList<>();
		try (Connection con = ConnectionFactory.getConnection(); 
			PreparedStatement pst = con.prepareStatement("select * from booking");
			ResultSet rs = pst.executeQuery()){
			while (rs.next()) {
				Booking b=new Booking();
				b.setEventid(rs.getString("eventid"));
				b.setTitle(rs.getString("name"));
				b.setDestination(rs.getString("destination"));
				b.setStatus(rs.getString("datetime"));
				list.add(b);
			}
			}	
			
		 catch (Exception e) {
			e.printStackTrace();
		}
		return list;
		}
	

		@Override
	public String modifyrecord(Booking booking1) {
		String status="failure";
		try (Connection con = ConnectionFactory.getConnection(); 
			PreparedStatement pst = con.prepareStatement("update booking set name=?,destination=?,"+"datetime=? where eventid=?")) {
			pst.setString(1, booking1.getTitle());
			pst.setString(2, booking1.getDestination());
			pst.setString(3, booking1.getStatus());
			pst.setString(4, booking1.getEventid());
			if (pst.executeUpdate() == 1) {
				status="success";
			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public String removerecord(String eventid)  {
		String status="failure";
		try (Connection con = ConnectionFactory.getConnection();
			PreparedStatement pst = con.prepareStatement("delete from booking where eventid=?")) {
			pst.setString(1, eventid);
			if (pst.executeUpdate() == 1) {
				status="success";
			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

}
