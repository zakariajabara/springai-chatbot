package eu.zakaria.springai.ebanking.chatbot_ebank.controllers;

import eu.zakaria.springai.ebanking.chatbot_ebank.agents.BankChatAgent;
import jakarta.ws.rs.core.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EbankChatBotController {

    // pour communiquer avec tous sorte de llm
    private final BankChatAgent bankChatAgent;

    public  EbankChatBotController(BankChatAgent bankChatAgent){
        this.bankChatAgent= bankChatAgent;
    }

    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN)
    public String chat(@RequestParam(name="query", defaultValue = "Bonjour") String query){
        return bankChatAgent.chat(query);
    }
}
