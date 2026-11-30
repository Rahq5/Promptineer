package com.rahq.promptineer.Service;

import org.springframework.stereotype.Service;

import com.rahq.promptineer.DTO.UserPromptRequestDTO;
import com.rahq.promptineer.DTO.modelPromptResponseDTO;


public interface SendToModelService {

    public modelPromptResponseDTO sendMessage(UserPromptRequestDTO userPromptDTO);

    
} 