package org.formation.proxybanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@Entity
@NoArgsConstructor
public class Agency {
    @Id
    @GeneratedValue
    private Long id;

    @Size(min = 5, max = 5, message = "Id is 5 digits long")
    private String agencyId;

    private ArrayList<Advisor> advisors;
}
