package eu.zakaria.springai.ebanking.ebankservice.service;

import eu.zakaria.springai.ebanking.ebankservice.entities.BankAccount;
import eu.zakaria.springai.ebanking.ebankservice.feign.CustomerRestFeign;
import eu.zakaria.springai.ebanking.ebankservice.model.Customer;
import eu.zakaria.springai.ebanking.ebankservice.repo.BankAccountRepo;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class BankAccountService {
    private final BankAccountRepo bankAccountRepo;
    private final CustomerRestFeign customerRestFeign;

    public BankAccountService(BankAccountRepo bankAccountRepo,CustomerRestFeign customerRestFeign){
        this.bankAccountRepo= bankAccountRepo;
        this.customerRestFeign= customerRestFeign;
    }

    @McpTool(description = "Get All Bank Accounts")
    public List<BankAccount> getBankAccounts(){
        return bankAccountRepo.findAll();
    }

    @McpTool(description = "Get Bank Account id")
    public BankAccount getBankAccount(@McpToolParam(description = "The Bank Accounr id") String id) {
        BankAccount bankAccount = bankAccountRepo.findById(id).orElseThrow(RuntimeException::new);
        bankAccount.setClient(customerRestFeign.getCustomerById(bankAccount.getCustomerId()));
        return bankAccount;
    }

    @McpTool(description = "Save Bank Account")
    public BankAccount saveAccount(@McpToolParam(description = "The Bank Account to save (solde, type, customerId") BankAccount bankAccount) {

        try {
            Customer customer = customerRestFeign.getCustomerById(bankAccount.getCustomerId());
            bankAccount.setId(UUID.randomUUID().toString());
            bankAccount.setCreated(new Date());
            return bankAccountRepo.save(bankAccount);
        }catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public List<BankAccount> findByClientId(long id) {
        return bankAccountRepo.findByCustomerId(id);
    }
}
