package eu.zakaria.springai.ebanking.customerservice.repo;

import eu.zakaria.springai.ebanking.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
}
