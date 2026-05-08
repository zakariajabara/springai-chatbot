package eu.zakaria.springai.ebanking.ebankservice;

import eu.zakaria.springai.ebanking.ebankservice.entities.BankAccount;
import eu.zakaria.springai.ebanking.ebankservice.service.BankAccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class EbankServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EbankServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(BankAccountService bankAccountService) {
		return args -> {
		for ( int i = 1; i<=3; i++) {
			for (int j = 0; j <4; j++) {
				bankAccountService.saveAccount(BankAccount.builder()
								.type(Math.random()>= 0.5 ? "DEBIT-ACCOUNT": "CREDIT-ACCOUNT")
								.solde(1000+Math.random()*2000)
								.customerId(i)
						.build());
			}
		}
		};
	}
}
