package pl.kacper.ceztask.repository;

import org.springframework.stereotype.Repository;
import pl.kacper.ceztask.model.Prescription;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PrescriptionRepository {
    private final Map<UUID, Prescription> prescriptions = new ConcurrentHashMap<>();

    public Prescription addPrescription(Prescription prescription) {
        prescriptions.put(prescription.getId(), prescription);
        return prescription;
    }

    public void deletePrescription(UUID id) {
        prescriptions.remove(id);
    }

    public void deleteAllByPatientPesel(String pesel){
        prescriptions.values().removeIf(p -> p.getPesel().equals(pesel));
    }

    public Optional<Prescription> findById(UUID id) {
        return Optional.ofNullable(prescriptions.get(id));
    }

    public List<Prescription> findByPatientPesel(String pesel) {
        return prescriptions.values().stream()
                .filter(p -> p.getPesel().equals(pesel))
                .toList();
    }
}
