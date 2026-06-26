package pl.kacper.ceztask.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.kacper.ceztask.dto.CreatePatient;
import pl.kacper.ceztask.exception.PatientAlreadyExistException;
import pl.kacper.ceztask.exception.PatientNotFoundException;
import pl.kacper.ceztask.model.Patient;
import pl.kacper.ceztask.repository.PatientRepository;
import pl.kacper.ceztask.repository.PrescriptionRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final PrescriptionRepository prescriptionRepository;

    // ADD
    public Patient addPatient(CreatePatient createPatient) {
        patientRepository.findByPesel(createPatient.getPesel())
                .ifPresent(patient -> {
                    throw new PatientAlreadyExistException(createPatient.getPesel());
                });

        Patient patientToAdd = Patient.builder()
                .pesel(createPatient.getPesel())
                .firstName(createPatient.getFirstName())
                .lastName(createPatient.getLastName())
                .build();

        return patientRepository.addPatient(patientToAdd);
    }

    // DELETE
    public void deletePatientByPesel(String pesel) {
        patientRepository.findByPesel(pesel)
                .orElseThrow(() -> new PatientNotFoundException(pesel));

        prescriptionRepository.deleteAllByPatientPesel(pesel);
        patientRepository.deleteByPesel(pesel);
    }

    // GET
    public List<Patient> findAllPatients() {
        return patientRepository.findAll();
    }

    public Patient findPatientByPesel(String pesel) {
        return patientRepository.findByPesel(pesel)
                .orElseThrow(() -> new PatientNotFoundException(pesel));
    }
}
