package com.rahq.promptineer.DTO;

import lombok.Data;

@Data 
public class UserPromptRequestDTO {

    // @inputSpaceValidation
    private String userPrompt;
    private String systemPrompt;


}
