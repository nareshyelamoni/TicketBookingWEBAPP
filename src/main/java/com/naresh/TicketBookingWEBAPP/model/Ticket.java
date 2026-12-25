package com.naresh.TicketBookingWEBAPP.model;

public class Ticket {

    private Integer ticketNumber;
    private String name;
    private String depature;
    private String arrival;
    private String dateOfJourney;
    private String status;
	public Integer getTicketNumber() {
		return ticketNumber;
	}
	public String getName() {
		return name;
	}
	public String getDepature() {
		return depature;
	}
	public String getArrival() {
		return arrival;
	}
	public String getDateOfJourney() {
		return dateOfJourney;
	}
	public String getStatus() {
		return status;
	}
	public void setTicketNumber(Integer ticketNumber) {
		this.ticketNumber = ticketNumber;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDepature(String depature) {
		this.depature = depature;
	}
	public void setArrival(String arrival) {
		this.arrival = arrival;
	}
	public void setDateOfJourney(String dateOfJourney) {
		this.dateOfJourney = dateOfJourney;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
}
