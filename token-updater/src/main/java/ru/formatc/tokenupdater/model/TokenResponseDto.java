package ru.formatc.tokenupdater.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TokenResponseDto {
    private String access_token;
    private int expires_in;
    private String token_type;
    private String scope;
    private String refresh_token;
}
