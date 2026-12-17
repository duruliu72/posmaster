package com.osudpotro.posmaster.securityadmistration.action;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ActionCreateRequest {
    @NotBlank(message = "Name is required.")
    private String name;
}