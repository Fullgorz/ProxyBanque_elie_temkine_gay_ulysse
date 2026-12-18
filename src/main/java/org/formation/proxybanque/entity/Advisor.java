package org.formation.proxybanque.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@NoArgsConstructor
public class Advisor {
    @Id
    @GeneratedValue
    private Long id;

    @OneToMany
    @JoinColumn(name = "advisor_id")
    private List<Client> clients;
}
