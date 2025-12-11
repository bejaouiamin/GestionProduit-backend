package com.spring.entites;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdateRequest {
    private String firstname;
    private String lastname;
    private String civilite;
    private Integer age;
    private String activiteProfessionnel;
    private String adresse;
    private String codePostal;
    private String ville;
}