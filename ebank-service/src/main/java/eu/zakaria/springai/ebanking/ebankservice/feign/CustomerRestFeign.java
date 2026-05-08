package eu.zakaria.springai.ebanking.ebankservice.feign;

import eu.zakaria.springai.ebanking.ebankservice.model.Customer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
@CircuitBreaker(name = "Client", fallbackMethod = "getDefaultClient")
public interface CustomerRestFeign {

    @GetMapping("/customers/{id}")
    Customer getCustomerById(@PathVariable Long id);

    default Customer getDefaultClient(Long id, Exception e) {
        return new Customer("default", "noMail",id);
    }

}
