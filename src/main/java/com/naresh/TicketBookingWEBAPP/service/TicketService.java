package com.naresh.TicketBookingWEBAPP.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.naresh.TicketBookingWEBAPP.model.Passenger;
import com.naresh.TicketBookingWEBAPP.model.Ticket;
@Service
public class TicketService implements ITicketService {
	
	String url="http://localhost:8485/TicketBookingApp/api/book-ticket/get-ticketnumber";
	String getUrl="http://localhost:8485/TicketBookingApp/api/book-ticket/get-ticket/{ticketNumber}";

	@Override
	public Integer registerPassenger(Passenger passenger) {
		RestTemplate restTemplate=new RestTemplate();
		ResponseEntity<Integer> res = restTemplate.postForEntity(url, passenger, Integer.class);
		return res.getBody();
	}

	@Override
	public Ticket getFullTicket(Integer ticketNumber) {
		RestTemplate restTemplate=new RestTemplate();
		ResponseEntity<Ticket> ticket = restTemplate.getForEntity(getUrl,Ticket.class,ticketNumber);
		Ticket tes = ticket.getBody();
		return tes;
	}

}
