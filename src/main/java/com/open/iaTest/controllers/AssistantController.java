package com.open.iaTest.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ia")
public class AssistantController {

    private final ChatClient chatClient;

    public AssistantController(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @GetMapping("/responder")
    public String responder(@RequestParam(defaultValue = "Quantos pokemons existem hoje na Pokédex?") String pergunta) {
        return chatClient.prompt().user(pergunta).call().content();
    }

    @GetMapping("/pokemon")
    public String pokemonResponse(@RequestParam(defaultValue = "Charmander") String pokemon) {
        String userPrompt = """
            Por favor, forneça todas as informações que você conhece sobre %s 
            e também sua primeira aparição no anime.
         """.formatted(pokemon);

        return chatClient.prompt().user(userPrompt).call().content();
    }
}
