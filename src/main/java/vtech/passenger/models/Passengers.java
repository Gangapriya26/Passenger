package vtech.passenger.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Passengers {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long passengerId;
	
	private String passengerFname;
	private String passengerLname;
	private String passengerEmail;
	public long getPassengerId() {
		return passengerId;
	}
	public void setPassengerId(long passengerId) {
		this.passengerId = passengerId;
	}
	public String getPassengerFname() {
		return passengerFname;
	}
	public void setPassengerFname(String passengerFname) {
		this.passengerFname = passengerFname;
	}
	public String getPassengerLname() {
		return passengerLname;
	}
	public void setPassengerLname(String passengerLname) {
		this.passengerLname = passengerLname;
	}
	public String getPassengerEmail() {
		return passengerEmail;
	}
	public void setPassengerEmail(String passengerEmail) {
		this.passengerEmail = passengerEmail;
	}
	
	

}
