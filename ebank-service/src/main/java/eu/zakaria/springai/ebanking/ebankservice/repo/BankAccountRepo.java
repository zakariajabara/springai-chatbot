package eu.zakaria.springai.ebanking.ebankservice.repo;

import eu.zakaria.springai.ebanking.ebankservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankAccountRepo extends JpaRepository<BankAccount, String> {
    List<BankAccount> findByCustomerId(long id);
}
