// dto/AuthResponse.java
package org.example.sprigsecurity.dto;

public record AuthResponse(
        String token,
        String email,
        String name) {

}
