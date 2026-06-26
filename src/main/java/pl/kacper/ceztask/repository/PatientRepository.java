package pl.kacper.ceztask.repository;

import org.springframework.stereotype.Repository;
import pl.kacper.ceztask.model.Patient;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PatientRepository {
    private final Map<String, Patient> patients = new ConcurrentHashMap<>();

    public Patient addPatient(Patient patient) {
        patients.put(patient.getPesel(), patient);
        return patient;
    }

    public void deleteByPesel(String pesel) {
        patients.remove(pesel);
    }

    public Optional<Patient> findByPesel(String pesel) {
        return Optional.ofNullable(patients.get(pesel));
    }

    public List<Patient> findAll() {
        return new ArrayList<>(patients.values());
    }
}
