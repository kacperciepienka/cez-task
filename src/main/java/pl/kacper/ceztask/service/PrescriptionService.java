package pl.kacper.ceztask.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.kacper.ceztask.dto.CreatePrescription;
import pl.kacper.ceztask.exception.PatientNotFoundException;
import pl.kacper.ceztask.exception.PrescriptionDoesNotBelongToPatientException;
import pl.kacper.ceztask.exception.PrescriptionNotFoundException;
import pl.kacper.ceztask.model.Patient;
import pl.kacper.ceztask.model.Prescription;
import pl.kacper.ceztask.repository.PatientRepository;
import pl.kacper.ceztask.repository.PrescriptionRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;
    private final PatientRepository patientRepository;

    // ADD
    public Prescription addPrescription(CreatePrescription createPrescription, String pesel) {
        patientRepository.findByPesel(pesel)
                .orElseThrow(() -> new PatientNotFoundException(pesel));

        Prescription prescription = Prescription.builder()
                .id(UUID.randomUUID())
                .pesel(pesel)
                .medicineName(createPrescription.getMedicineName())
                .dose(createPrescription.getDose())
                .build();

        return prescriptionRepository.addPrescription(prescription);
    }

    // DELETE
    public void deletePrescription(String pesel, UUID id) {
        Patient patient = patientRepository.findByPesel(pesel)
                .orElseThrow(() -> new PatientNotFoundException(pesel));

        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new PrescriptionNotFoundException(id));

        if (!prescription.getPesel().equals(patient.getPesel())) {
            throw new PrescriptionDoesNotBelongToPatientException();
        }

        prescriptionRepository.deletePrescription(id);
    }

    // GET
    public List<Prescription> findPrescriptionByPatientPesel(String pesel) {
        Patient patient = patientRepository.findByPesel(pesel)
                .orElseThrow(() -> new PatientNotFoundException(pesel));

        return prescriptionRepository.findByPatientPesel(pesel);
    }
}
