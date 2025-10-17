package vtech.passenger.contrllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import vtech.passenger.models.Passengers;
import vtech.passenger.services.PassengerServiceImplementation;

@RestController
@RequestMapping("/passenger")
public class PassengerController {
	@Autowired
	public PassengerServiceImplementation passService;
	
	@GetMapping("/getall")
	public List<Passengers> getAll(){
		return passService.getAllPassengers(null);
		
	}
	
	@GetMapping("/getid/{Id}")
	public ResponseEntity<Passengers> getById(@PathVariable Long Id) {
		Passengers pass = passService.getById(Id);
		if (pass == null)
				{
					return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);				
				}
		return ResponseEntity.ok(pass);
 	}
	
	@PostMapping("/add")
	public ResponseEntity<Passengers> create(@RequestBody Passengers passenger){
		Passengers passengers= passService.create(passenger);
		return new ResponseEntity("Created",HttpStatus.CREATED);
	}
	@PutMapping("/update/{Id}")
	public ResponseEntity<String> Update(@PathVariable Long Id, @RequestBody Passengers passenger){
		
		Passengers passenger1= passService.update(Id, passenger);
		return ResponseEntity.ok("Updated");
	}
	@DeleteMapping("/delete/{Id}")
	public ResponseEntity<Passengers> delete(@PathVariable Long Id){
		passService.delete(Id);
		return new ResponseEntity("Passenger not found",HttpStatus.NOT_FOUND);
	}

	
	


}
