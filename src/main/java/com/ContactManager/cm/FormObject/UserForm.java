package com.ContactManager.cm.FormObject;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class UserForm {
    @NotBlank(message = "username is required")
    @Size(min=3,message = "min 3 characters are required")
    private String name;
    @Email(message = "invalid email address")
    @NotBlank(message = "Email is required")
    private String email;
    @Size(min = 8 ,max=12,message = "invalid phone number")
    private String phoneNumber;
    @NotBlank(message = "password is req")
    @Size(min=6,message = "min 6 characters are required")
    private String password;
    @NotBlank(message = "about is required")
    private String about;
}
