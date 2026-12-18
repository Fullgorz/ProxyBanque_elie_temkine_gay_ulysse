package org.formation.proxybanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;

@Data
@Entity
@NoArgsConstructor
public class Client {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Client needs to have a firstname")
    private String firstname;

    @NotBlank(message = "Client needs to have a lastname")
    private String lastname;

    private ArrayList<Account> accounts;

    private String address;

    private String postcode;

    private String city;

    private String phone;
}
