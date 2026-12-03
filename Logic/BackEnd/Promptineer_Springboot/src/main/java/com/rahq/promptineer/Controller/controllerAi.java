package com.rahq.promptineer.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


import com.rahq.promptineer.DTO.UserPromptRequestDTO;
import com.rahq.promptineer.DTO.ModelPromptResponseDTO;
import com.rahq.promptineer.Service.SendToModelService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
public class controllerAi {

    private SendToModelService sendToModelService;

    public controllerAi(SendToModelService sendToModelService) {
        this.sendToModelService = sendToModelService;
    }
    

    // endpoint where other front-ends send the user's prompt to 
    // returns the ai model response
    @PostMapping("/enhancePrompt")
    public ResponseEntity<String> askModelPrompt(@RequestBody UserPromptRequestDTO dto) {
        
        // Missing exception in case of failure
        ModelPromptResponseDTO modelDTO = sendToModelService.sendMessage(dto);
        
        return ResponseEntity.ok(modelDTO.getModelResponse().toString());
    }
    
    
    
    
}
