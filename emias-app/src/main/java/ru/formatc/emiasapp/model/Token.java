package ru.formatc.emiasapp.model;

import lombok.Data;

@Data
public class Token {
    String access_token;
    int expires_in;
    String token_type;
    String scope;
    String refresh_token;
}
