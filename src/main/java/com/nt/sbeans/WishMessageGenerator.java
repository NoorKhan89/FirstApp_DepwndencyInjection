package com.nt.sbeans;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wmg")
public class WishMessageGenerator {

	@Autowired
	private LocalDateTime datetime;
	
	// b.methode
	public String genereMessage(String user)
	{
		int hour = datetime.getHour();// 24 hour 
		// genert wish message
		
		if (hour < 12) 
			return "Good Maoring" +user;
		
		
		else if (hour > 16) 
			return "Goods After noon "+user;
		
		
		else if (hour < 20) 
			return "Good Evning "+user;
		else 
		return "Good Night :"+user;
		
		
		
	
		
	}
}
