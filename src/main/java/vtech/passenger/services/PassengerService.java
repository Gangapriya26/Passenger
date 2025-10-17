package vtech.passenger.services;

import java.util.List;

import vtech.passenger.models.Passengers;

public interface PassengerService {
	 List<Passengers> getAllPassengers(Long id);
	 Passengers getById(Long id);
	 Passengers create(Passengers passengers);
	 Passengers update(Long id,Passengers passengers);
	 void delete(Long id);
	 

}
