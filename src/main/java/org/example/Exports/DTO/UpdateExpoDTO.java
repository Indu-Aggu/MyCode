package org.example.Exports.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateExpoDTO {
    @NotNull
    private  Integer clientExpoId;
    private String lastName;
    private String firstName;

    private String expoProduct;
    @Min(value = 1)
    private Integer expoQuantity;
    private String expoCountry;
}
