package com.pattisian.passenger_service.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "passengers")
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", length = 50)
    @NotBlank
    @Size(min=3, max=50)
    private String firstName;
    @Column(name = "last_name", length = 50)
    @NotBlank
    @Size(min=2, max=50)
    private String lastName;
    @OneToMany(
            mappedBy = "passenger",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Phone> phoneNumbers;
    @Column(name = "passport_id", unique = true, length = 9)
    @NotBlank
    @Size(min=7, max=9)
    private String passportId;
    @Column(name = "email", unique = true, nullable = false)
    @Email
    @NotBlank
    private String email;
    @Column(name = "birth_date", nullable = false)
    @Past
    @NotNull
    private LocalDate birthdate;
    @NotBlank
    @Column(name = "citizenship", nullable = false, length = 20)
    @Size(min = 5, max = 20)
    private String citizenship;


    public Passenger() {

    }

    public Passenger(String firstName, String lastName, String passportId, String email, LocalDate birthdate, String citizenship) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passportId = passportId;
        this.email = email;
        this.birthdate = birthdate;
        this.citizenship = citizenship;
        this.phoneNumbers = new ArrayList<>();
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Phone> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void addPhoneNumber(Phone phone) {
        this.phoneNumbers.add(phone);
        phone.setPassenger(this);
    }

    public void removePhoneNumber(Phone phone) {
        this.phoneNumbers.remove(phone);
        phone.setPassenger(null);
    }

    public String getPassportId() {
        return passportId;
    }

    public void setPassportId(String passportId) {
        this.passportId = passportId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getCitizenship() {
        return citizenship;
    }

    public void setCitizenship(String citizenship) {
        this.citizenship = citizenship;
    }

    @Override
    public String toString() {
        return "Passenger: " +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Passenger passenger)) return false;
        return Objects.equals(firstName, passenger.firstName) && Objects.equals(lastName, passenger.lastName) && Objects.equals(passportId, passenger.passportId) && Objects.equals(birthdate, passenger.birthdate) && Objects.equals(citizenship, passenger.citizenship);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, passportId, birthdate, citizenship);
    }
}
