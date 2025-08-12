package ru.formatc.tokenupdater.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.formatc.tokenupdater.model.RefreshTokenDto;
import ru.formatc.tokenupdater.model.Token;
import ru.formatc.tokenupdater.model.TokenResponseDto;
import ru.formatc.tokenupdater.repository.TokenRepository;

import java.util.Scanner;

@Slf4j
@Service
@RequiredArgsConstructor
public class TokenUpdateService {
    private final TokenRepository tokenRepository;
    private final RestTemplate restTemplate;


    public void updateToken() {
        Token token = tokenRepository.findTopByOrderByIdDesc();
        RefreshTokenDto refreshToken = new RefreshTokenDto(token.getRefreshtoken());
        String url = "https://emias.info/web-api/refreshTokens/";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", token.getEitoken());
        HttpEntity<RefreshTokenDto> requestEntity = new HttpEntity<>(refreshToken, headers);
        try {
            ResponseEntity<TokenResponseDto> responseEntity = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    TokenResponseDto.class
            );
            TokenResponseDto tokenResponseDto = responseEntity.getBody();
            Token newToken = new Token();
            newToken.setEitoken(tokenResponseDto.getAccess_token());
            newToken.setRefreshtoken(tokenResponseDto.getRefresh_token());
            tokenRepository.save(newToken);
            log.info("Refresh token updated to " + newToken.getRefreshtoken());
            log.info("EI token updated to " + newToken.getEitoken());
        } catch (Exception e) {
            log.error("Ошибка при обновлении токена");
            System.out.println(e.getMessage());
        }
    }

}
