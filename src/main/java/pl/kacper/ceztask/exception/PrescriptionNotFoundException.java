package pl.kacper.ceztask.exception;

import java.util.UUID;

public class PrescriptionNotFoundException extends RuntimeException {
    public PrescriptionNotFoundException(UUID id) {
        super("Prescription with id: " + id + " does not exist");
    }
}
