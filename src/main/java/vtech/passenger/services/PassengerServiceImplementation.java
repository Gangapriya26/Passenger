package vtech.passenger.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vtech.passenger.models.Passengers;
import vtech.passenger.repository.PassengerRepository;

@Service
public class PassengerServiceImplementation  implements PassengerService{
	
	@Autowired
	public PassengerRepository passRepo;

	@Override
	public List<Passengers> getAllPassengers(Long id) {
		return passRepo.findAll();
	}

	@Override
	public Passengers getById(Long id) {
		return passRepo.findById(id).orElse(null);
	}

	@Override
	public Passengers create(Passengers passengers) {
		return passRepo.save(passengers);
	}

	@Override
	public Passengers update(Long id, Passengers passengers) {
		Passengers existingPassenger=getById(id);
		existingPassenger.setPassengerFname(passengers.getPassengerFname());
		existingPassenger.setPassengerLname(passengers.getPassengerLname());
		existingPassenger.setPassengerEmail(passengers.getPassengerEmail());
		passRepo.save(existingPassenger);
		return existingPassenger;
	}

	@Override
	public void delete(Long id) {
		passRepo.deleteById(id);
		
	}



}
