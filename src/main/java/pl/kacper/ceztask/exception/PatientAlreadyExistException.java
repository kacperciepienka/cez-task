package pl.kacper.ceztask.exception;

public class PatientAlreadyExistException extends RuntimeException {
    public PatientAlreadyExistException(String pesel) {
        super("Patient with this PESEL: " + pesel + " already exist");
    }
}
