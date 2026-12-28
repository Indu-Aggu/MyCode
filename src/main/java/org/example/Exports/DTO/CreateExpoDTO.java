package org.example.Exports.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateExpoDTO {
    @NotNull
    private  Integer clientExpoId;
    @NotBlank
    private String lastName;
    private String firstName;
    @NotBlank
    private String expoProduct;
    @NotNull
    @Min(value = 1)
    private Integer expoQuantity;
    @NotBlank
    private String expoCountry;
}
