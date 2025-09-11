package com.vikoba.vikoba_backend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Setter
@Getter
@Builder
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @JsonProperty("email")
    @Column(name = "email")
    private String email;

    @JsonProperty("username")
    @Column(name = "username")
    private String username;

    @JsonProperty("phone_number")
    @Column(name = "phone_number")
    private String phone_number;

    @JsonProperty("nida_number") // Changed from "nidaNumber" to "nida_number"
    @Column(name = "nida_number")
    private String nidaNumber;

    @JsonProperty("registration_number")
    @Column(name = "registration_number")
    private String registration_number;


    @JsonProperty("password")
    @Column(name = "password")
    private String password;

    @JsonProperty("role")
    @Column(name = "role")
    private String roles;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id", referencedColumnName = "id")
    private Profile profile;
}