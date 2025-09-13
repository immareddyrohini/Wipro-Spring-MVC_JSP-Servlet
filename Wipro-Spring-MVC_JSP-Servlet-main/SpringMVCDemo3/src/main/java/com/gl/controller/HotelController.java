package com.gl.controller;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gl.controller.Hotel;

@Controller
public class HotelController {
	
	@RequestMapping("/")
	public String getForm() {
		
		return "hotelForm";
		
	}
	
	
	@PostMapping("/submitform")
	public String saveHotel(@RequestParam("name") String name, @RequestParam("address") String address) {
		

		          HotelService service = new HotelService();
		         boolean status =    service.saveHotel(name, address);
		         
		         if(status == true) {
		        	 return "savedHotel";
		         }
		         else 
		         {
						return "failedHotel";
		         }
		         
		         
	}
	
	
	
	@RequestMapping("/hotel/list")
	public String getList(Model model) {
		
		
		HotelService service = new HotelService();
		
	    List<Hotel> hotels = service.getAllHotels();
	    
	    if(hotels == null) {
	    	
	    	return "hotelListError";
	    }
	    else {
	    	model.addAttribute("hotellist", hotels);
	    	
	    	return "hotelList";
	    	
	    }
		
	
	}

}
