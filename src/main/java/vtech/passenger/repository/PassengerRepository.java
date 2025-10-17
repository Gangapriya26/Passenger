package vtech.passenger.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import vtech.passenger.models.Passengers;

public interface PassengerRepository extends JpaRepository<Passengers, Long> {

}
