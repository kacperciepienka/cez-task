package pl.kacper.ceztask.model;

import lombok.*;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    private String pesel;
    private String firstName;
    private String lastName;
}
