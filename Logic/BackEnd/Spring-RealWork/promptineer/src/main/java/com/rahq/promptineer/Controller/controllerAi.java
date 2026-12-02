package com.rahq.promptineer.Controller;

import org.modelmapper.ModelMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


import com.rahq.promptineer.DTO.UserPromptRequestDTO;
import com.rahq.promptineer.DTO.ModelPromptResponseDTO;
import com.rahq.promptineer.Service.SendToModelService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
public class controllerAi {

    

    
    private final ChatClient chatClient;   
    private SendToModelService sendToModelService;

    private ModelMapper modelMapper;


    // public controllerAi(ChatClient.Builder builder) {
    // this.chatClient = builder.build();


    public controllerAi(ChatClient.Builder builder, SendToModelService sendToModelService, ModelMapper modelMapper) {
        this.chatClient = builder.build();
        this.sendToModelService = sendToModelService;
        this.modelMapper = modelMapper;
    }
    


    @GetMapping("/ai")
    public String generation(String userInput) {

        userInput = "hello claude am just verifying the conection to you ";

        return this.chatClient.prompt()
            .user(userInput)
            .call()     // this sends the call to the llm 
            .content();// this waits for llm to respond as a string
    }

    @GetMapping("/test")
    public String generate(@RequestParam (value = "message", defaultValue = "tell a dad joke about me") String msg) {

        return chatClient.prompt()
                    .user(msg)
                    .call()
                    .content();
        
    }

    @PostMapping("/testing")
    public ResponseEntity<String> askModelPrompt(@RequestBody UserPromptRequestDTO dto) {
        
        System.out.println(dto);

        ModelPromptResponseDTO modelDTO = sendToModelService.sendMessage(dto);
        
        return ResponseEntity.ok(modelDTO.getModelResponse().toString());
    }
    
    
    
    
}
