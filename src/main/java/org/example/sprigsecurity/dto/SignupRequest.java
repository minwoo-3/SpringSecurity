// dto/SignupRequest.java
package org.example.sprigsecurity.dto;

public record SignupRequest(
        String email,
        String password,
        String name) {

}
