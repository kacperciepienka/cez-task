package pl.kacper.ceztask.model;

import lombok.*;

import java.util.UUID;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Prescription {
    private UUID id;  // special unique number for prescription for better searching
    private String pesel;
    private String medicineName;
    private String dose;
}
