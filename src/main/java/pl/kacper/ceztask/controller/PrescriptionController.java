package pl.kacper.ceztask.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.kacper.ceztask.dto.CreatePrescription;
import pl.kacper.ceztask.model.Prescription;
import pl.kacper.ceztask.service.PrescriptionService;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/patients/{pesel}/prescriptions")
public class PrescriptionController {
    private final PrescriptionService prescriptionService;

    // POST
    @PostMapping
    public ResponseEntity<Prescription> addPrescription(
            @Valid @RequestBody CreatePrescription createPrescription,
            @PathVariable String pesel) {

        Prescription prescription = prescriptionService.addPrescription(createPrescription, pesel);
        return ResponseEntity.status(HttpStatus.CREATED).body(prescription);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrescription(
            @PathVariable String pesel,
            @PathVariable UUID id) {

        prescriptionService.deletePrescription(pesel, id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping()
    public ResponseEntity<List<Prescription>> findPrescriptionByPatientPesel(
            @PathVariable String pesel) {

        List<Prescription> prescriptions = prescriptionService.findPrescriptionByPatientPesel(pesel);
        return ResponseEntity.ok(prescriptions);
    }
}
