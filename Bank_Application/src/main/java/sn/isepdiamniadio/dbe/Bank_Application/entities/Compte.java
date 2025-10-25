package sn.isepdiamniadio.dbe.Bank_Application.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.integration.IntegrationProperties;

@Entity
@Data
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private Double solde;

    @ManyToOne
    private IntegrationProperties.RSocket.Client client;
}
