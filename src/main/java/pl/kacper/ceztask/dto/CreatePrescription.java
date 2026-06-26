package pl.kacper.ceztask.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.validator.constraints.Length;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreatePrescription {
    @NotBlank(message = "Medicine name is required")
    @Length(min = 2, max = 150, message = "Medicine name must be between 2 and 150 characters")
    private String medicineName;

    @NotBlank(message = "Dose is required")
    @Length(min = 1, max = 40, message = "Dose must be between 1 and 40 characters")
    private String dose;
}
