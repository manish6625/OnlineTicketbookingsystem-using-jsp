package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.Booking;

public class BookingDaoImpl implements BookingDao {

	@Override
	public void save(Object obj) {
		String sql = "insert into booking values(?,?,?,?)";
				try (Connection con = ConnectionFactory.getConnection();
						PreparedStatement pst = con.prepareStatement(sql)) {
					pst.setString(1,  ((Booking) obj).getEventid());
					pst.setString(2,  ((Booking) obj).getTitle());
					pst.setString(3, ((Booking) obj).getDestination());
					pst.setString(4,  ((Booking) obj).getStatus());
					pst.executeUpdate();
					} catch (Exception e) {
			e.printStackTrace();
					}
	}
	
	
	@Override
	public Booking findById1(String eventid){
		String sql="select * from booking where eventid=?";
		Booking booking=null;
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setString(1, eventid);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				booking=new Booking();
				booking.setEventid(rs.getString("eventid"));
				booking.setTitle(rs.getString("name"));
				booking.setDestination(rs.getString("destination"));
				booking.setStatus(rs.getString("datetime"));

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
		String sql="select * from booking";
		try (Connection con = ConnectionFactory.getConnection(); 
			PreparedStatement pst = con.prepareStatement(sql);
			ResultSet rs = pst.executeQuery()){
			while (rs.next()) {
				list.add(new Booking(
				rs.getString("eventid"),
				rs.getString("name"),
				rs.getString("destination"),
				rs.getString("datetime")));
			}
			}	
			
		 catch (Exception e) {
			e.printStackTrace();
		}
		return list;
		}
	

		@Override
	public void modifyrecord(Booking booking1) {
		String sql="update booking set name=?,destination=?,"+"datetime=? where eventid=?";
		try (Connection con = ConnectionFactory.getConnection(); 
			PreparedStatement pst = con.prepareStatement(sql)) {
			pst.setString(1, booking1.getTitle());
			pst.setString(2, booking1.getDestination());
			pst.setString(3, booking1.getStatus());
			pst.setString(4, booking1.getEventid());
			pst.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void removerecord(String eventid)  {
		String sql="delete from booking where eventid=?";
		try (Connection con = ConnectionFactory.getConnection();
			PreparedStatement pst = con.prepareStatement(sql)) {
			pst.setString(1, eventid);
			pst.executeUpdate();


		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
