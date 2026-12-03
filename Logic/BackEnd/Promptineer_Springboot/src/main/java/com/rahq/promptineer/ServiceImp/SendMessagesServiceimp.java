package com.rahq.promptineer.ServiceImp;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.rahq.promptineer.SystemPromptProvider;
import com.rahq.promptineer.DTO.UserPromptRequestDTO;
import com.rahq.promptineer.DTO.ModelPromptResponseDTO;
import com.rahq.promptineer.Service.SendToModelService;



@Service 
public class SendMessagesServiceimp implements SendToModelService{

    private final ChatClient chatClient;  

    public SendMessagesServiceimp(ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    @Override
    public ModelPromptResponseDTO sendMessage(UserPromptRequestDTO userPromptDTO) {
       
        // Define the object that going to carry over the model reponse 
       ModelPromptResponseDTO modelResponse = new ModelPromptResponseDTO();

        //inject in the system prompt into request object
        userPromptDTO.setSystemPrompt(SystemPromptProvider.SYSTEM_PROMPT);

        //Simple validtion point 
        //WARNING: when continues multi-spaces this will cause this validation to fail
        // example: sending this will be accepted ---> "beast          f     "
        String[] wordsCount = userPromptDTO.getUserPrompt().split(" ");
        
        if (wordsCount.length<5) {
           
            // it should throw an exception here 
            modelResponse.setModelResponse("ERROR: not enough words add more");
            return modelResponse;

        }else{

            modelResponse.setModelResponse(submitPrompt(userPromptDTO));
            return modelResponse;
        }

        
    }

    // submit the user prompt only function
    public String submitPrompt(UserPromptRequestDTO userPrompt){

        //send the request dto containing both of system and user's prompts, then return model response
        return this.chatClient.prompt()
            .system(userPrompt.getSystemPrompt())
            .user(userPrompt.getUserPrompt())
            .call()     
            .content();
    }

    
}
