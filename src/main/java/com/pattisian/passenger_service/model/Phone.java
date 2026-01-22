package com.pattisian.passenger_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

@Entity
@Table(name = "phone_numbers",
    uniqueConstraints = {
        @UniqueConstraint(name = "UC_areaCode_number", columnNames = {"area_code", "number"})
    })
public class Phone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    @Column(name = "area_code", length = 5, nullable = false)
    private String areaCode;
    @NotBlank
    @Column(name = "number", length = 20, nullable = false)
    private String number;

    //LAZY  JOIN FETCH
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "passenger_id")
    @JsonIgnore
    private Passenger passenger;

    public Phone() {

    }

    public Phone(String areaCode, String number, Passenger passenger) {
        this.areaCode = areaCode;
        this.number = number;
        this.passenger = passenger;
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Phone: " + areaCode + " " + number;
    }


}
