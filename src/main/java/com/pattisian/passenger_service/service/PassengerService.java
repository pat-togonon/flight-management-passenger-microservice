package com.pattisian.passenger_service.service;

import com.pattisian.passenger_service.model.Passenger;
import com.pattisian.passenger_service.model.Phone;
import jakarta.transaction.Transactional;

import java.util.List;

public interface PassengerService {
    @Transactional
    Passenger addPassenger(Passenger passenger);

    //remove passenger
    @Transactional
    void removePassenger(Long id);

    // update passenger
    @Transactional
    Passenger addPhoneNumber(Long id, String areaCode, String number);

    // get one passenger
    @Transactional
    Passenger getOnePassengerById(Long id);

    // get all passenger
    @Transactional
    List<Passenger> getAllPassengers();

    List<Phone> getAllPhoneNumbersOfOnePassenger(Long id);

    @Transactional
    void removePhoneNumber(Long phoneId);

    public boolean isExistingPassenger(String passportId);
}
