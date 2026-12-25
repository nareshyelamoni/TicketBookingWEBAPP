package com.naresh.TicketBookingWEBAPP.web;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.naresh.TicketBookingWEBAPP.model.Passenger;
import com.naresh.TicketBookingWEBAPP.service.ITicketService;
import com.naresh.TicketBookingWEBAPP.model.Ticket;
@Controller
public class TicketController {
	
	@Autowired
	private ITicketService service;
	
	@PostMapping("/book-ticket")
	public String bookTicket(@ModelAttribute Passenger passenger,Model model) {
		Integer ticketNumber = service.registerPassenger(passenger);
		model.addAttribute("ticketNumber", ticketNumber);
		return "index";
	}
	
	@GetMapping("/passenger-form")
	public String bookTicketForm(@ModelAttribute Passenger passenger,Model model) {
		model.addAttribute("passenger", new Passenger());
		return "index";
	}
	
	@GetMapping("/ticket-form")
	public String TicketForm(@ModelAttribute Passenger passenger,Model model) {
		model.addAttribute("passenger", new Passenger());
		return "ticket-form";
	}
	
	@GetMapping("/get-ticket")
	public String getTicket(@RequestParam("ticketNumber")Integer ticketNumber,Model model) {
		Ticket ticket = service.getFullTicket(ticketNumber);
		model.addAttribute("ticket", ticket);
		return "ticket-info";
	}

}
