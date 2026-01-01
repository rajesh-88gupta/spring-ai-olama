package com.spring.olama.spring_ai_olama.service;


import com.spring.olama.spring_ai_olama.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ChatServiceImp implements ChatService {

    private ChatClient chatClient;

    public ChatServiceImp(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

//    public ChatServiceImp(ChatClient.Builder builder) {
//        this.chatClient = builder.build();
//    }

//    @Override
//    public String chat(String query) {
//        Prompt prompt1 = new Prompt(query);
//        var content = Objects.requireNonNull(chatClient.prompt(prompt1)
//                        .call()
//                        .chatResponse())
//                .getResult()
//                .getOutput()
//                .getText();
//
//        return content;
//    }

//    @Override
//    public Tut chat(String query) {
//        Prompt prompt1 = new Prompt(query);
//        Tut tutorial = chatClient
//                .prompt(prompt1)
//                .call()
//                .entity(Tut.class);
//        return  tutorial;
//    }

    @Override
    public List<Tut> chat(String query) {
        Prompt prompt1 = new Prompt(query);
        List<Tut> tutorials = chatClient
                .prompt(prompt1)
                .call()
                .entity(new ParameterizedTypeReference<List<Tut>>() {
                });
        return tutorials;
    }


//    @Override
//    public String chat(String query) {
//        String prompt = "tell me about virat Kohali";
//        Prompt prompt1 = new Prompt(prompt);
//        var content =chatClient.prompt(prompt1)
//                .call()
//                .content();
//
////        String content =chatClient.prompt()
////                .user(prompt)
////                .system("As as expert in cricket")
////                .call()
////                .content();
//        return content;
//    }

//    String  prompt = "tell me about Dhoni";
//    Prompt prompt1 = new Prompt(prompt);
//    @Override
//    public String chat(String query) {
//        var metadata = chatClient
//                .prompt(prompt1)
//                .call()
//                .chatResponse()
//                .getMetadata();
//
//        System.out.println(metadata);
//        return "";
//    }

}
