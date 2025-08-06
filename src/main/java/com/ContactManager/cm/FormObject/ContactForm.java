package com.ContactManager.cm.FormObject;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactForm {
    @NotBlank(message = "contact name is required")
    @Size(min = 3,message = "name must have at least 3 characters")
    private String name;

    @Email(message = "invalid email address")
    @NotBlank(message = "Email is required")
    private String email;

    @Size(min = 8 ,max=12,message = "invalid phone number")
    private String phoneNumber;

    @NotBlank(message = "Address is required")
    private String address;


    private String description;

    private boolean favourite;

    private String sociallink;

    private String linkedin;

    private MultipartFile profileimage;

}
