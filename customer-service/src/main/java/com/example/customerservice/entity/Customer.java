
package com.example.customerservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min=2, max=100,message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message="Email is required")
    @Email(message = "Invalid Email format")
    private String email;

    @NotBlank(message="Phone number is required")
    @Pattern(
        regexp="^[0-9]{10}$",
        message="Phone number must contain exactly 10 digits"
    )
    private String phone;

    private String address;


}