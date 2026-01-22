package com.pattisian.passenger_service.repository;

import com.pattisian.passenger_service.model.Passenger;
import com.pattisian.passenger_service.model.Phone;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {


    Optional<Passenger> findByPassportId(String passportId);

    @Query("SELECT p FROM Phone p WHERE p.areaCode = :areaCode AND p.number = :number")
    Phone getPhoneByAreaCodeAndNumber(@Param("areaCode") String areaCode, @Param("number") String number);

    @Query("SELECT p FROM Phone p WHERE p.passenger.id = :id")
    List<Phone> getAllPhoneNumbersOfOnePassenger(@Param("id") Long id);

    @Modifying
    @Query("DELETE FROM Phone p WHERE p.id = :phoneId")
    void deletePhoneById(@Param("phoneId") Long phoneId);

    @Query("SELECT p FROM Passenger p LEFT JOIN FETCH p.phoneNumbers WHERE p.id = :id")
    Optional<Passenger> findPassengerById(@Param("id") Long id);

    @Query("SELECT p FROM Passenger p LEFT JOIN FETCH p.phoneNumbers")
    List<Passenger> findAllPassengers();
}

