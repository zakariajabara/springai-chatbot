package eu.zakaria.springai.ebanking.ebankservice.entities;

import eu.zakaria.springai.ebanking.ebankservice.model.Customer;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BankAccount {
    @Id
    private String id;
    private String type;
    private double solde;
    private long customerId;
    private Date created;

    @Transient
    private Customer client;
}
