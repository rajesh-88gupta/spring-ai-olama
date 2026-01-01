package com.spring.olama.spring_ai_olama.controller;

import com.spring.olama.spring_ai_olama.entity.Tut;
import com.spring.olama.spring_ai_olama.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
//import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/chat")
public class ChatController {

//    private final ChatClient chatClient;
    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

//    public ChatController(ChatClient.Builder chatClientBuilder) {
//        this.chatClient = chatClientBuilder.build();
//    }
//     private  ChatClient openAiChatClient;
//     private  ChatClient ollamaChatClient;

//    public ChatController(@Qualifier("openAiChatClient") ChatClient openAiChatClient, @Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
//        this.openAiChatClient = openAiChatClient;
//        this.ollamaChatClient = ollamaChatClient;
//    }

//    public ChatController(ChatModel chatModel) {
//        System.out.println(chatModel.getClass().getName());
//        this.chatClient = ChatClient.builder(chatModel).build();
//    }

//    public ChatController(OpenAiChatModel openAiChatModel, OllamaChatModel ollamaChatModel){
//        this.openAiChatClient= ChatClient.builder(openAiChatModel).build();
//        this.ollamaChatClient =ChatClient.builder(ollamaChatModel).build();
//    }

//    @GetMapping
//    public ResponseEntity<String> chat(@RequestParam("q") String query) {
//        String response = chatClient
//                .prompt(query)
//                .call()
//                .content();
//
//        return ResponseEntity.ok(response);
//    }

//    @GetMapping
//    public ResponseEntity<String> chat(@RequestParam("q") String query) {
//        String response = openAiChatClient
//                .prompt(query)
//                .call()
//                .content();
//
//        return ResponseEntity.ok(response);
//    }

//    @GetMapping
//    public ResponseEntity<String> chat(@RequestParam("q") String query) {
//        String response = chatClient
//                .prompt(query)
//                .call()
//                .content();

//        return ResponseEntity.ok(chatService.chat(query));
//    }

//    @GetMapping
//    public ResponseEntity<Tut> chat(@RequestParam("q") String query) {
////        String response = chatClient
////                .prompt(query)
////                .call()
////                .content();
//
//        return ResponseEntity.ok(chatService.chat(query));
//    }

    @GetMapping
    public ResponseEntity<List<Tut>> chat(@RequestParam("q") String query){
        return ResponseEntity.ok(chatService.chat(query));
    }
}
