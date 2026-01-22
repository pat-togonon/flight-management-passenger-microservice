package com.pattisian.passenger_service.dto;

public class PhoneRequestDTO {
    private String areaCode;
    private String number;

    public PhoneRequestDTO(String areaCode, String number) {
        this.areaCode = areaCode;
        this.number = number;
    }

    public String getAreaCode() {
        return areaCode;
    }

    public String getNumber() {
        return number;
    }
}
