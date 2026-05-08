package eu.zakaria.springai.ebanking.ebankservice.controllers;

import eu.zakaria.springai.ebanking.ebankservice.entities.BankAccount;
import eu.zakaria.springai.ebanking.ebankservice.service.BankAccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class BankAccountController {

    private final BankAccountService bankAccountService;

    public BankAccountController(BankAccountService bankAccountService){
        this.bankAccountService= bankAccountService;
    }

    @GetMapping
    public List<BankAccount> getBankAccounts(){
        return bankAccountService.getBankAccounts();
    }

    @GetMapping("/customer/{id}")
    public List<BankAccount> getCoustomerBankAccounts(@PathVariable long id){
        return bankAccountService.findByClientId(id);
    }
    @GetMapping("/{id}")
    public BankAccount getBankAccount(@PathVariable String id){
        return bankAccountService.getBankAccount(id);
    }

    @PostMapping
    public BankAccount saveBankAccount(@RequestBody BankAccount bankAccount){
        return bankAccountService.saveAccount(bankAccount);
    }
}
