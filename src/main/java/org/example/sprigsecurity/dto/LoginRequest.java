// dto/LoginRequest.java
package org.example.sprigsecurity.dto;

public record LoginRequest(
        String email,
        String password) {

}
