package com.pattisian.passenger_service.dto;

public class RecordFinderDTO {
    private String passportId;
    private String message;

    public RecordFinderDTO(String passportId, String message) {
        this.passportId = passportId;
        this.message = message;
    }

    public String getPassportId() {
        return passportId;
    }

    public void setPassportId(String passportId) {
        this.passportId = passportId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "The passenger with a passport ID of " + passportId + " is " + message;
    }
}
