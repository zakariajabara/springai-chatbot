package eu.zakaria.springai.ebanking.ebankservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {
    private String name;
    private String email;
    private Long id;
}
