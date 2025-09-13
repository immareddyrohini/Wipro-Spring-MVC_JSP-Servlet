package com.gl.controller;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

public class SimCardService {
	
	
    public boolean addSim(String name, String plan) {
    	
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
		
		
		String insertSql = "insert into simcard (name, plan) values(?, ?)";
		
		
		
		template.update(insertSql,name, plan);
		
		return true;
		
	}catch(Exception e) {
		System.out.println("Error: " +e.getMessage());
		return false;
	
    	
    	
    }
    }
        
        
       public List<SimCard> getAllSimCards(){
        	
        	
        	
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
        			
        			String selectSql = "select * from simcard";
        			
        			List<SimCard> cards = template.query(selectSql, new RowMapper() {

        				@Override
        				public Object mapRow(ResultSet rs, int rowNum) {
        					// TODO Auto-generated method stub
        					
        				try {
        					SimCard card = new SimCard();
        					   card.setId(rs.getInt(1));
        					   card.setName(rs.getString(2));
        					   card.setPlan(rs.getString(3));
        					
        					
        					return card;
        					
        				}catch(Exception ex) {
        					ex.printStackTrace();
        					return null;
        				}
        					
        				}
        				
        				
        			});
        			
        			
        			
        			return cards;
        			
        		
        		
        	} 
        		catch(Exception ex) {
        		
        		System.out.println("error: "+ ex.getMessage());
        		return null;
        		}
        }

}

