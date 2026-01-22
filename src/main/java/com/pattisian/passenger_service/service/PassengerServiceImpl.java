package com.pattisian.passenger_service.service;

import com.pattisian.passenger_service.model.Passenger;
import com.pattisian.passenger_service.model.Phone;
import com.pattisian.passenger_service.repository.PassengerRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PassengerServiceImpl implements PassengerService {

    private PassengerRepository passengerRepository;
    private static final Logger log = LoggerFactory.getLogger(PassengerService.class);

    @Autowired
    public PassengerServiceImpl(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    public boolean isExistingPassenger(String passportId) {

        Optional<Passenger> existingPassenger = passengerRepository.findByPassportId(passportId);

        return existingPassenger.isPresent();
    }

    @Transactional
    @Override
    public Passenger addPassenger(Passenger passenger) {
        log.info("Starting an addPassenger transaction. Payload: {}", passenger);

        Optional<Passenger> existingPassenger = passengerRepository.findByPassportId(passenger.getPassportId());

        if (existingPassenger.isPresent()) {
            log.info("Successfully found an existing passenger: {}. Won't add it in again.", existingPassenger.get());
            return existingPassenger.get();
        }
        log.info("Didn't find an existing or duplicate passenger. Saving it now...");
        return passengerRepository.save(passenger);
    }

    //remove passenger
    @Transactional
    @Override
    public void removePassenger(Long id) {
        log.info("Attempting to remove a passenger with an ID: {}", id);
        Optional<Passenger> passenger = passengerRepository.findById(id);

        if (passenger.isPresent()) {
            log.info("Passenger is found. Deleting now...");
            passengerRepository.delete(passenger.get());
            log.info("Deleted successfully.");
        } else {
            log.warn("Passenger not found. No deletion transaction to attempt.");
            throw new EntityNotFoundException("Passenger not found with ID: " + id);
        }
    }
    // update passenger
    @Transactional
    @Override
    public Passenger addPhoneNumber(Long id, String areaCode, String number) {
        Optional<Passenger> existingPassenger = passengerRepository.findById(id);

        if (existingPassenger.isPresent()) {
            Passenger passengerToUpdate = existingPassenger.get();

            if (passengerRepository.getPhoneByAreaCodeAndNumber(areaCode, number) != null) {
                return existingPassenger.get();
                //throw new DataIntegrityViolationException("Phone number is already existing.");
            } else {
                passengerToUpdate.addPhoneNumber(new Phone(areaCode, number, passengerToUpdate));
                return passengerRepository.save(passengerToUpdate);
            }
        } else {
            throw new EntityNotFoundException("Passenger not found with ID: " + id);
        }
    }
    // get one passenger
    @Transactional
    @Override
    public Passenger getOnePassengerById(Long id) {
        Optional<Passenger> existingPassenger = passengerRepository.findPassengerById(id);
        if (existingPassenger.isPresent()) {
            Passenger p = existingPassenger.get();
            return p;
        } else {
            throw new EntityNotFoundException("Passenger not found with ID: " + id);
        }
    }

    // get all passenger
    @Transactional
    @Override
    public List<Passenger> getAllPassengers() {
        List<Passenger> allPassengers = passengerRepository.findAllPassengers();
        return allPassengers;
    }

    @Override
    public List<Phone> getAllPhoneNumbersOfOnePassenger(Long id) {
        return passengerRepository.getAllPhoneNumbersOfOnePassenger(id);
    }

    //remove phone num

    @Transactional
    @Override
    public void removePhoneNumber(Long phoneId) {
        passengerRepository.deletePhoneById(phoneId);
    }

}
