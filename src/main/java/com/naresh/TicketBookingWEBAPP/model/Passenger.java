package com.naresh.TicketBookingWEBAPP.model;

public class Passenger {
	
	private Integer pid;
	private String name;
	private String depature;
	private String arrival;
	private String dateOfJourney;
	public Integer getPid() {
		return pid;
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
	public void setPid(Integer pid) {
		this.pid = pid;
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
	@Override
	public String toString() {
		return "Passenger [pid=" + pid + ", name=" + name + ", depature=" + depature + ", arrival=" + arrival
				+ ", dateOfJourney=" + dateOfJourney + "]";
	}
	public Passenger(Integer pid, String name, String depature, String arrival, String dateOfJourney) {
		super();
		this.pid = pid;
		this.name = name;
		this.depature = depature;
		this.arrival = arrival;
		this.dateOfJourney = dateOfJourney;
	}
	public Passenger() {
		super();
	}
	
}
