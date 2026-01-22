package com.example.demo;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class HotelRowMapper implements RowMapper<Hotel> {

	@Override
	public Hotel mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method stub
		Hotel h1 = new Hotel();
		h1.setHid(rs.getInt(1));
		h1.setHname(rs.getString(2));
		h1.setHcity(rs.getString(3));
		h1.setPrice(rs.getInt(4));
		return h1;
	}
}
