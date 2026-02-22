package com.abade.first_api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="movies")
public class Movie {
    @Id //Diz ao código que é um IDENTIFICADOR
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Gera automaticamente o valor do ID
    private Long id;
    private String name;
    private String gender;
    private int minimalAge;
}
