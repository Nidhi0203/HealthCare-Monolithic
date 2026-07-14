package com.health.healthcare_api.exception;

public class AppointmentAlreadyBookedException extends RuntimeException {

    public AppointmentAlreadyBookedException(String message) {
        super(message);
    }
}