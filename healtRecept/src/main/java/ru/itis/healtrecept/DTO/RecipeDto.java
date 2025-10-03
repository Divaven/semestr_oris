package ru.itis.healtrecept.DTO;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecipeDto {
    private Long id;
    private String title;
    private String image;
    private String description;
    private List<String> ingredients;
    private String instructions;
}
