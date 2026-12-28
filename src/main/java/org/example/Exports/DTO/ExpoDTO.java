package org.example.Exports.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;
@Data
public class ExpoDTO {
    @NotNull
    private  Integer clientExpoId;
    private String lastName;
    private String firstName;

    private String expoProduct;
    @Min(value = 1)
    private Integer expoQuantity;
    private String expoCountry;
}
