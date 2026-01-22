package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HotelRepository {
	@Autowired
	JdbcTemplate jdbcT;
	
	//add a method to get all hotels
	public List<Hotel> getAll()
	{
		String sql = "SELECT * FROM HOTELS";
		return jdbcT.query(sql, new HotelRowMapper());
	}
	public List<Hotel> getById(String hid)
	{
		String sql = "SELECT * FROM HOTELS WHERE hid="+Integer.parseInt(hid);
		return jdbcT.query(sql, new HotelRowMapper());
	}
}
