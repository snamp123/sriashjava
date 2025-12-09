package com.ni.security.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Role {
    private String name;  // Example: "ROLE_USER" or "ROLE_ADMIN"
}
