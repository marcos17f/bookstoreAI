package com.bookstore.ai.controllers;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/bookstore")
public class BookstoreAssistantController {


    private final OpenAiChatModel chatModel;

    public BookstoreAssistantController(OpenAiChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping("/informations")
   public String bookstoreChat(@RequestParam(value = "message", defaultValue = "Quais sao os livros de java dos ultimos anos?")String message) {
       return chatModel.call(message);
   }

//    @GetMapping("/informations")
//    public ChatResponse bookstoreChatEx2(@RequestParam(value = "message", defaultValue = "Quais sao os livros de java dos ultimos anos?")String message) {
//        return chatModel.call(new Prompt(message));
//    }

    @GetMapping("/reviews")
    public String bookstoreReviews(@RequestParam(value = "book", defaultValue = "Springboot")String book) {
        PromptTemplate promptTemplate = new PromptTemplate("""
                        Por favor, me forneça
                        um breve resumo do livro {book}.
                        """);
            promptTemplate.add("book",book);
        return this.chatModel.call(promptTemplate.create()).getResult().getOutput().getText();
    }

    @GetMapping("/stream/informations")
    public Flux<ChatResponse> bookstoreChatStream(@RequestParam(value = "message", defaultValue = "Quais sao os livros de java dos ultimos anos?")String message) {
        return chatModel.stream(new Prompt(message));
    }
}
