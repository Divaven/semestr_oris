package ru.itis.healtrecept.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfileForm {

    private Long id;

    private String profileName;

    private String bio;

}
