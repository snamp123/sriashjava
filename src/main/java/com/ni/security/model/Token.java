package com.ni.security.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("tokens")
public class Token {

    @Id
    private String id;

    private String userId;       // link to User collection

    private String token;
    private String refreshToken;

    private boolean expired;
    private boolean revoked;
}
