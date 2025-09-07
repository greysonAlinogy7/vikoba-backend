package com.vikoba.vikoba_backend.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "profile")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @JsonProperty("username")
    @Column(name = "username")
    private String username;

    @JsonProperty("phone_number")
    @Column(name = "phone_number")
    private String phone_number;

    @JsonProperty("email")
    @Column(name = "email")
    private String email;

    @JsonProperty("nida_number") // Changed from "nidaNumber" to "nida_number"
    @Column(name = "nida_number")
    private String nidaNumber;

    @JsonProperty("registration_number")
    @Column(name = "registration_number")
    private String registration_number;


    @OneToOne(mappedBy = "profile")
    private User user;


    @OneToOne
    @JoinColumn(name = "image_id", referencedColumnName = "id")
    private Image image;

}
