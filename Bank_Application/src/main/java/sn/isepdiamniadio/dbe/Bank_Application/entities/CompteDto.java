package sn.isepdiamniadio.dbe.Bank_Application.entities;

import lombok.Value;
import org.springframework.boot.autoconfigure.integration.IntegrationProperties;

import java.io.Serializable;

/**
 * DTO for {@link Compte}
 */
@Value
public class CompteDto implements Serializable {
    Long id;
    String numero;
    Double solde;
    IntegrationProperties.RSocket.Client client;
}