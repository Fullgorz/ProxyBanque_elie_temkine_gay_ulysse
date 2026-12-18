package org.formation.proxybanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@Entity
@NoArgsConstructor
public class Advisor {
    @Id
    @GeneratedValue
    private Long id;

    private ArrayList<Client> clients;
}
