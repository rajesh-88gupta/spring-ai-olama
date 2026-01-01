package com.spring.olama.spring_ai_olama.service;

import com.spring.olama.spring_ai_olama.entity.Tut;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ChatService {
//    String chat(String query);
//    Tut chat(String query);
    List<Tut> chat(String query);
}
