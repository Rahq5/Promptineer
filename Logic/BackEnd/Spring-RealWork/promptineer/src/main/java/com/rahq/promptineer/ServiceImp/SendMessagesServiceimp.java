package com.rahq.promptineer.ServiceImp;

import org.springframework.stereotype.Service;

import com.rahq.promptineer.SystemPromptProvider;
import com.rahq.promptineer.DTO.UserPromptRequestDTO;
import com.rahq.promptineer.DTO.ModelPromptResponseDTO;
import com.rahq.promptineer.Service.SendToModelService;


@Service 
public class SendMessagesServiceimp implements SendToModelService{

    @Override
    public ModelPromptResponseDTO sendMessage(UserPromptRequestDTO userPromptDTO) {
        
        /*
        missing things here

        1. take user dto and add the system prompt to it 

        2. add filtering when user prompt is less than 5 words
            2.1. should never accept sentences less than 5 words
            2.2. should never accept continous spaces like in "beast          f     "

        3. if all valid then send prompts to model

        4. return response to user 
        */
       
       ModelPromptResponseDTO modelResponse = new ModelPromptResponseDTO();

        userPromptDTO.setSystemPrompt(SystemPromptProvider.SYSTEM_PROMPT);

        //WARNING: when continues multi-spaces this will cause this validation to fail
        // example: sending this will be accepted ---> "beast          f     "
        String[] wordsCount = userPromptDTO.getUserPrompt().split(" ");

        if (wordsCount.length<5) {
           
            modelResponse.setModelResponse("ERROR: not enough words add more");
            return modelResponse;
        }else{
            modelResponse.setModelResponse("all working GREAT JOB");
            return modelResponse;
        }

        

        
    }

    
}
