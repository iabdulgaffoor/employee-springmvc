package com.ag.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactForm {
  private Long id;

  @NotBlank(message = "Name is Required.")
  private String name;

  @NotBlank(message = "Subject is Required")
  private String subject;

  @NotBlank(message = "Message is Required")
  @Size(max = 500, message = "Message too long")
  private String message;

  @NotBlank(message = "Mail is Required")
  @Email(message = "Invalid Email format")
  private String email;
}
