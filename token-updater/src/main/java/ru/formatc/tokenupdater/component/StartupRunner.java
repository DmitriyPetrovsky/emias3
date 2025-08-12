package ru.formatc.tokenupdater.component;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.formatc.tokenupdater.service.TokenUpdateService;

@Component
@RequiredArgsConstructor
public class StartupRunner {
    private final TokenUpdateService tokenUpdateService;

    @Scheduled(fixedRate = 20 * 60 * 1000)
    public void updateToken() {
        System.out.println("=== Обновляю токен ===");
        tokenUpdateService.updateToken();
    }
}