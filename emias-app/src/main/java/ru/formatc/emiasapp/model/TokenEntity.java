package ru.formatc.emiasapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "token")
@Getter
@Setter
public class TokenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "eitoken")
    private String eitoken;
    @Column(name = "refreshtoken")
    private String refreshtoken;
}