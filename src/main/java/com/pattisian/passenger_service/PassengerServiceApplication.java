package com.pattisian.passenger_service;

import com.pattisian.passenger_service.model.Passenger;
import com.pattisian.passenger_service.model.Phone;
import com.pattisian.passenger_service.repository.PassengerRepository;
import com.pattisian.passenger_service.service.PassengerServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@EnableDiscoveryClient
public class PassengerServiceApplication {

	public static void main(String[] args) {

        SpringApplication.run(PassengerServiceApplication.class, args);

	}
    /*
    @Bean
    public CommandLineRunner runTests(PassengerServiceImpl myService, PassengerRepository repo) {
        return args -> {
            System.out.println("----------testing--------");

            Passenger pat = new Passenger("Pat", "Togonon", "123456789", "pat@gmail.com", LocalDate.of(1994, 11, 12), "Filipino");
            System.out.println(pat + " is created.");

            Passenger savedPat = myService.addPassenger(pat);
            System.out.println("Saved! " + savedPat);

            Passenger paul = new Passenger("Paul", "Imaginary", "2212121", "paul@gmail.com", LocalDate.of(1994, 11, 12), "Filipino");
            System.out.println(paul + " is created.");

            Passenger savedPaul = myService.addPassenger(paul);
            System.out.println("Saved! " + savedPaul);

            List<Passenger> allPassengers = myService.getAllPassengers();
            System.out.println("Total passengers in db: " + allPassengers.size());

            //Passenger updatedPaul = myService.addPhoneNumber(savedPaul.getId(), "63", "900000015");
           // System.out.println("Paul's numbers: " + updatedPaul.getPhoneNumbers());

           myService.addPhoneNumber(savedPat.getId(), "63", "9611111200");
            myService.addPhoneNumber(savedPat.getId(), "63", "9611111210");

            //System.out.println("Paul numbers: " + savedPaul.getPhoneNumbers());
            System.out.println("Pat's numbers:");
            List<Phone> phoneNumbers = myService.getAllPhoneNumbersOfOnePassenger(savedPat.getId());
            for (Phone p : phoneNumbers) {
                System.out.println(p);
            }

           // System.out.println("-----Removing a phone number------");
            myService.removePhoneNumber(phoneNumbers.get(0).getId());
            List<Phone> phoneNumbers2 = myService.getAllPhoneNumbersOfOnePassenger(savedPat.getId());
            for (Phone p : phoneNumbers2) {
                System.out.println(p);
            }


            System.out.println("------Fetching one passenger------");
            Passenger patFromDb = myService.getOnePassengerById(savedPat.getId());
            System.out.println("------Fetched one passenger------");
            System.out.println(patFromDb.getPhoneNumbers());
            System.out.println("------Fetching all passengers------");
            List<Passenger> allPassengersFromDb = myService.getAllPassengers();
            System.out.println(allPassengersFromDb.get(0).getPhoneNumbers());

            System.out.println("--------testing done---------");

        };

    }
            */

}
