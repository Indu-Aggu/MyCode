package org.example.Exports.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "CLIENT_EXPO")
@Data
public class ExpoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "EXPO_ID",initialValue = 1)
    @Column(name="client_expo_id")
    private  Integer clientExpoId;
    @Column(name="last_name")
    private String lastName;
    @Column(name="first_name")
    private String firstName;
    @Column(name="expo_product")
    private String expoProduct;
    @Column(name="expo_quantity")
    private Integer expoQuantity;
    @Column(name="expo_country")
    private String expoCountry;
}
