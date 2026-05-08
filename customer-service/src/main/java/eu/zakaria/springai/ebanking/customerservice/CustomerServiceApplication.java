package eu.zakaria.springai.ebanking.customerservice;

import eu.zakaria.springai.ebanking.customerservice.entities.Customer;
import eu.zakaria.springai.ebanking.customerservice.srvice.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerService customerService) {
		return args -> {
			List<String> values = List.of("Zola", "Hugo","Jelloun");
			values.forEach((name -> customerService.saveCustomer(Customer.builder()
							.name(name)
							.email(name+"@yahoo,de")
					.build())));
		};
	};
}
