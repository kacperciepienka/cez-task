package pl.kacper.ceztask.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.hibernate.validator.constraints.Length;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreatePatient {

    @NotBlank(message = "Pesel is required")
    @Pattern(regexp = "\\d{11}", message = "PESEL must contain exactly 11 digits (only DIGITS)")
    private String pesel;

    @NotBlank(message = "First name is required")
    @Length(min = 2, max = 60, message = "First name must be between 2 and 60 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Length(min = 2, max = 60, message = "Last name must be between 2 and 60 characters")
    private String lastName;
}
