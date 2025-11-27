package com.deckmanager.server.api.dto;

import java.util.Map;

public interface IUserDetails {
    String getName();
    String getPreferredUsername();
    String getPicture();
    String getEmail();
    Boolean getEmailVerified();
    String getUpdatedAt();
    String getAuth0Identifier();
    Map<String, Object> getAdditionalProperties();
    
}