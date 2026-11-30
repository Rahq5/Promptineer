package com.rahq.promptineer.ServiceImp;

import org.springframework.stereotype.Service;

import com.rahq.promptineer.DTO.UserPromptRequestDTO;
import com.rahq.promptineer.DTO.modelPromptResponseDTO;
import com.rahq.promptineer.Service.SendToModelService;


@Service 
public class SendMessagesServiceimp implements SendToModelService{

    @Override
    public modelPromptResponseDTO sendMessage(UserPromptRequestDTO userPromptDTO) {
        
        /*
        missing things here

        1. take user dto and add the system prompt to it 
        2. add filtering when user prompt is less than 5 words
        3. if all valid then send prompts to model
        4. return response to user 
        
        */ 
    }

    
}
