package com.gl.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SimCardController {
	
	
	@RequestMapping("/")
	public String getForm() {
		
		return "simForm";
	}
	
	
	@PostMapping("/submitform")
	public String simForm(@RequestParam("name") String name, @RequestParam("plan") String plan) {
		
		SimCardService service  = new SimCardService();
		
		boolean status = service.addSim(name, plan);
		
		if(status == true) {
			return "SimSaved";
		}
		else {
			return "SimFailed";
		}
		
		
	}
	
	
	@RequestMapping("/simcard/list")
	public String simDetails(Model model) {
		
		SimCardService service = new SimCardService();
		List<SimCard> cardlist = service.getAllSimCards();
		
		if(cardlist == null) {
			return "SimFailedList";
		}
		else {
			model.addAttribute("simcardlist", cardlist);
			
			return "SimList";
		}
		
		
		
	}

}
