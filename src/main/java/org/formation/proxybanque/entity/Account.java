package org.formation.proxybanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Entity
@NoArgsConstructor
public class Account {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Opening an account requires an account number")
    String accountNumber;

    @Positive(message = "We do not allow negative balance")
    Float balance;

    Date openedAt;
}
