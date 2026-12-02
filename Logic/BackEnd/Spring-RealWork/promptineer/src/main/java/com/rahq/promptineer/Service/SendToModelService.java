package com.rahq.promptineer.Service;

import org.springframework.stereotype.Service;

import com.rahq.promptineer.DTO.ModelPromptResponseDTO;
import com.rahq.promptineer.DTO.UserPromptRequestDTO;


public interface SendToModelService {
    

    public ModelPromptResponseDTO sendMessage(UserPromptRequestDTO userPromptDTO);

    
} 