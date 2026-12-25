package com.naresh.TicketBookingWEBAPP.service;

import com.naresh.TicketBookingWEBAPP.model.Passenger;
import com.naresh.TicketBookingWEBAPP.model.Ticket;

public interface ITicketService {
	
	public Integer registerPassenger(Passenger passenger);
	public Ticket getFullTicket(Integer ticketNumber);

}
