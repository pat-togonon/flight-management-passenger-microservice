package com.pattisian.passenger_service.controller;

import com.pattisian.passenger_service.dto.PhoneRequestDTO;
import com.pattisian.passenger_service.dto.RecordFinderDTO;
import com.pattisian.passenger_service.model.Passenger;
import com.pattisian.passenger_service.model.Phone;
import com.pattisian.passenger_service.service.PassengerService;
import com.pattisian.passenger_service.service.PassengerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/passenger/")
public class PassengerController {

    PassengerService passengerService;

    @Autowired
    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    //homepage
    @GetMapping("")
    public String viewHome() {
        return "Hello Pat! This is the Passenger microservice. Yahoooo";
    }
    //get one passenger
    @GetMapping("{id}")
    public Passenger findPassengerById(@PathVariable Long id) {
        return passengerService.getOnePassengerById(id);

    }
    // get all passenger
    @GetMapping("all")
    public List<Passenger> getAllPassengers() {
        return passengerService.getAllPassengers();
    }

    // add a new passenger
    @PostMapping("")
    public Passenger addPassenger(@RequestBody Passenger passenger) {
        return passengerService.addPassenger(passenger);
    }

    //check if existing
    @GetMapping("record-finder/{passportId}")
    public RecordFinderDTO findExistingRecord(@PathVariable String passportId) {
        if (!StringUtils.hasText(passportId)) {
            throw new IllegalArgumentException("Invalid Passport ID.");
        }

        if (passengerService.isExistingPassenger(passportId)) {
            return new RecordFinderDTO(passportId, "Found. No need to add this into record again.");
        }

        return new RecordFinderDTO(passportId, " Not found. Please add this into the record.");
    }

    // add phone numbers
    @PutMapping("{id}")
    public Passenger addPhoneNumber(@PathVariable Long id, @RequestBody PhoneRequestDTO phoneData) {
        return passengerService.addPhoneNumber(id, phoneData.getAreaCode(), phoneData.getNumber());
    }
    // delete one passenger
    @DeleteMapping("{id}")
    public void deletePassenger(@PathVariable Long id) {
        passengerService.removePassenger(id);
    }
    // get all phone numbers of a passenger
    @GetMapping("{id}/phone")
    public List<Phone> getAllPassengerPhones(@PathVariable Long id) {
        return passengerService.getAllPhoneNumbersOfOnePassenger(id);
    }

    @DeleteMapping("phone/{phoneId}")
    public void deletePhoneNumber(@PathVariable Long phoneId) {
        passengerService.removePhoneNumber(phoneId);
    }


}
