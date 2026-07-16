package com.example.shopowner.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "shopowner")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Shopowner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Owner Name must not be blank")
    private String ownerName;

    @NotBlank(message = "Shop Name must not be blank")
    private String shopName;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Mobile must not be blank")
    @Pattern(regexp = "\\d{10}", message = "Mobile number must be 10 digits")
    private String mobile;

    @NotBlank(message = "Address must not be blank")
    private String address;
}