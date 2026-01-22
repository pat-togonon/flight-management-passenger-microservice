package com.pattisian.passenger_service.repository;

import com.pattisian.passenger_service.model.Passenger;
import com.pattisian.passenger_service.model.Phone;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;

import java.time.LocalDate;
import java.util.Optional;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
@ActiveProfiles("test")
public class PassengerRepositoryTests {

    @Autowired
    public PassengerRepository passengerRepository;
    private Passenger testPassenger;


    @BeforeEach
    void setup() {
        testPassenger = new Passenger("Testa", "Testing", "1111111", "test@gmail.com", LocalDate.parse("2025-11-10"), "TestCitizen");

        Passenger savedPassenger = passengerRepository.save(testPassenger);
        Phone newPhone = new Phone("63", "111111111", savedPassenger);
        savedPassenger.addPhoneNumber(newPhone);
        passengerRepository.save(savedPassenger);
    }

    @AfterEach
    void tearDown() {
        passengerRepository.deleteAll();
    }

    @Test
    public void findByPassportId_whenPassengerDoesNotExist_shouldReturnOptionalEmpty() {
        //Arrange
        String passengerId = "2222222";

        //Act
        Optional<Passenger> existingPassenger = passengerRepository.findByPassportId(passengerId);

        //Assert
        Assertions.assertTrue(existingPassenger.isEmpty(), "Optional should be empty when no passenger is found.");

    }

    @Test
    public void save_whenPassengerIsValid_shouldReturnSavedPassenger() {
        Passenger paul = new Passenger("Paul", "Sy", "12121212", "paul@gmail.com", LocalDate.of(1994,11, 12), "TestCiti");

        Passenger savedPaul = passengerRepository.save(paul);
        Assertions.assertNotNull(savedPaul.getId());
        Assertions.assertTrue(savedPaul.getId() > 0);

        Optional<Passenger> existingPassenger = passengerRepository.findPassengerById(savedPaul.getId());
        Assertions.assertTrue(existingPassenger.isPresent());
        Assertions.assertFalse(existingPassenger.isEmpty());

        Passenger paulFromDb = existingPassenger.get();

        Assertions.assertEquals(paulFromDb, savedPaul);
    }




}
