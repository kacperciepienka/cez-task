package pl.kacper.ceztask.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.kacper.ceztask.dto.CreatePatient;
import pl.kacper.ceztask.model.Patient;
import pl.kacper.ceztask.service.PatientService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/patients")
public class PatientController {
    private final PatientService patientService;

    // POST
    @PostMapping
    public ResponseEntity<Patient> addPatient(
            @Valid @RequestBody CreatePatient createPatient) {

        Patient patient = patientService.addPatient(createPatient);
        return ResponseEntity.status(HttpStatus.CREATED).body(patient);
    }

    // DELETE
    @DeleteMapping("/{pesel}")
    public ResponseEntity<Void> deletePatientByPesel(
            @PathVariable String pesel) {

        patientService.deletePatientByPesel(pesel);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // GET
    @GetMapping
    public ResponseEntity<List<Patient>> findAllPatients() {

        List<Patient> patients = patientService.findAllPatients();
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/{pesel}")
    public ResponseEntity<Patient> findPatientByPesel(
            @PathVariable String pesel) {

        Patient patient = patientService.findPatientByPesel(pesel);
        return ResponseEntity.ok(patient);
    }
}
