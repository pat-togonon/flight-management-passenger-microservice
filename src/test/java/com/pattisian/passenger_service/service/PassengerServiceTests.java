package com.pattisian.passenger_service.service;

import com.pattisian.passenger_service.model.Passenger;
import com.pattisian.passenger_service.repository.PassengerRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PassengerServiceTests {

    @Mock
    private PassengerRepository passengerRepository;

    @InjectMocks
    private PassengerServiceImpl passengerService;

    private Passenger testPassenger;

    @BeforeEach
    void setup() {
        testPassenger = new Passenger("Pat Test", "Togonon Test", "01010101", "test@gmail.com", LocalDate.of(1994, 11, 12), "Filipino");

        testPassenger.setId(null);
    }

    @Test
    void addPassenger_whenPassengerIsAlreadyExisting_shouldReturnPassengerFromDb() {
        Passenger savedPassenger = testPassenger;
        savedPassenger.setId(1L);

        when(passengerRepository.findByPassportId(any(String.class))).thenReturn(Optional.of(testPassenger));

        Passenger resultPassenger = passengerService.addPassenger(testPassenger);

        Assertions.assertNotNull(resultPassenger, "Result should not be null.");
        Assertions.assertEquals(1L, resultPassenger.getId());

        verify(passengerRepository, times(1)).findByPassportId(testPassenger.getPassportId());
        verify(passengerRepository, never()).save(any(Passenger.class));
        verifyNoMoreInteractions(passengerRepository);
    }

    @Test
    void addPassenger_whenPassengerRecordIsNotExistingYet_shouldSaveAndReturnPassenger() {
        Passenger savedPassenger = testPassenger;
        savedPassenger.setId(1L);

        when(passengerRepository.findByPassportId(any(String.class))).thenReturn(Optional.empty());
        when(passengerRepository.save(any(Passenger.class))).thenReturn(savedPassenger);

        Passenger resultPassenger = passengerService.addPassenger(testPassenger);

        Assertions.assertNotNull(resultPassenger, "Result should not be null.");
        Assertions.assertEquals(1L, resultPassenger.getId());

        verify(passengerRepository, times(1)).findByPassportId(testPassenger.getPassportId());
        verify(passengerRepository, times(1)).save(testPassenger);
        verifyNoMoreInteractions(passengerRepository);
    }

    @AfterEach
    void cleanUp() {
        testPassenger = null;
    }




}
