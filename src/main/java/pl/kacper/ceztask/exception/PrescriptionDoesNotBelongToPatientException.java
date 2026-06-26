package pl.kacper.ceztask.exception;

public class PrescriptionDoesNotBelongToPatientException extends RuntimeException {
    public PrescriptionDoesNotBelongToPatientException() {
        super("PESEL in prescription is different than Patient PESEL");
    }
}
