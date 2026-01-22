package edu.met.p1;

import org.springframework.jdbc.core.*;
import java.util.*;

public class ProductDao {
	JdbcTemplate jdbcT;

	public ProductDao(JdbcTemplate jdbcT) {
		super();
		this.jdbcT = jdbcT;
	}
	
	//create a method to fetch all records from products table
	List<Product> getAllProducts()
	{
		String selQ = "select * from myproducts";
		return (List<Product>) jdbcT.query(selQ, new ProductRowMapper());
	}
	
}
