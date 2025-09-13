package com.gl.controller;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

public class HotelService {
	
	
	public boolean saveHotel(String name, String address) {
		
            try {
			
			String url = "jdbc:mysql://localhost:3306/hiber_2025";
			String user = "root";
			String pass = "Tsaiteja@8919";
			
			SimpleDriverDataSource dataSource = new SimpleDriverDataSource();
			dataSource.setDriver(new com.mysql.cj.jdbc.Driver());
			dataSource.setUrl(url);
			dataSource.setUsername(user);
			dataSource.setPassword(pass);
			
			JdbcTemplate template = new JdbcTemplate(dataSource);
			
			
			String inserSql = "insert into hotel (name, address) values(?, ?)";
			
			
			
			template.update(inserSql,name, address);
			
			return true;
			
		}catch(Exception e) {
			System.out.println("Error: " +e.getMessage());
			return false;
		}
	}
	
	
	public List<Hotel> getAllHotels(){
		
		
	try {
			
			
			String url = "jdbc:mysql://localhost:3306/hiber_2025";
			String user = "root";
			String pass = "Tsaiteja@8919";
			
			SimpleDriverDataSource dataSource = new SimpleDriverDataSource();
			dataSource.setDriver(new com.mysql.cj.jdbc.Driver());
			dataSource.setUrl(url);
			dataSource.setUsername(user);
			dataSource.setPassword(pass);
			
			JdbcTemplate template = new JdbcTemplate(dataSource);
			
			String selectSql = "select * from hotel";
			
			List<Hotel> Hotels = template.query(selectSql, new RowMapper() {

				@Override
				public Object mapRow(ResultSet rs, int rowNum) {
					// TODO Auto-generated method stub
					
				try {
					
					Hotel hotel = new Hotel();
					
					hotel.setId(rs.getInt(1));
					hotel.setName(rs.getString(2));
					hotel.setAddress(rs.getString(3));
					
					return hotel;
					
				}catch(Exception ex) {
					ex.printStackTrace();
					return null;
				}
					
				}
				
				
			});
			
			
			
			return Hotels;
			
		
		
	} 
		catch(Exception ex) {
		
		System.out.println("error: "+ ex.getMessage());
		return null;
		}
	}
	
	
	}


