package com.spring.olama.spring_ai_olama.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
//import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
        return builder
                .defaultAdvisors()
                .defaultSystem("You are a helpful coding assistant. you are an expert in coding.")
                .defaultOptions(OllamaChatOptions.builder()
                        .model("llama3")
                        .temperature(0.7)
                        .topK(100)
                        .build())
                .build();
    }

//    @Bean(name = "openAiChatClient")
//    public ChatClient openAiChatModel(OpenAiChatModel chatModel) {
//        return ChatClient.builder(chatModel).build();
//    }

//


//    @Bean(name = "ollamaChatClient")
//    public ChatClient ollamaChatModel(OllamaChatModel chatModel) {
//        return ChatClient.builder(chatModel).build();
//    }
}
