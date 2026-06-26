package pl.kacper.ceztask.exception;

import pl.kacper.ceztask.model.Patient;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(String pesel) {
        super("Patient with this PESEL: " + pesel + " does not exist");
    }
}
