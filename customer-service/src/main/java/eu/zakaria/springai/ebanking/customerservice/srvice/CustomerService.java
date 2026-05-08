package eu.zakaria.springai.ebanking.customerservice.srvice;

import eu.zakaria.springai.ebanking.customerservice.entities.Customer;
import eu.zakaria.springai.ebanking.customerservice.repo.CustomerRepo;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepo customerRepo;

    public CustomerService(CustomerRepo customerRepo){
        this.customerRepo= customerRepo;
    }

    @McpTool(description = "Get all Customers")
    public List<Customer> getCustomers(){
        return customerRepo.findAll();
    }

    @McpTool(description = "Find a Customer by id")
    public Customer getCustomer(@McpToolParam(description = "The customer id") Long id) {
        return customerRepo.findById(id).orElseThrow(() -> new RuntimeException());
    }

    @McpTool(description = "save a new customer")
    public Customer saveCustomer(@McpToolParam(description = "The customer to save ") Customer customer){
        return customerRepo.save(customer);
    }
}
