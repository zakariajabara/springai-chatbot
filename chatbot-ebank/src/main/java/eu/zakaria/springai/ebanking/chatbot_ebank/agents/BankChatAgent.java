package eu.zakaria.springai.ebanking.chatbot_ebank.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.model.tool.ToolCallingManager;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class BankChatAgent {

    // pour communiquer avec tous sorte de llm
    private final ChatClient chatClient;

    public  BankChatAgent(ChatClient.Builder chatClient, ChatMemory chatMemory, ToolCallbackProvider tools){
        System.out.println("-------");

        System.out.println(tools.getToolCallbacks());
        this.chatClient= chatClient
                .defaultSystem("""
                        Vous etes un assistant chargé de répondre aux questions de l'utilisateur 
                        á propos des clients et comptes bancaires en fonction du context fourni.
                        Si aucun contexte n'est fournis, répond avec KEINE AHNUNG
                        """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
               .defaultToolCallbacks(tools)
                .build();
    }

    public String chat(String query){
        return chatClient.prompt(query).call().content();
    }
}
