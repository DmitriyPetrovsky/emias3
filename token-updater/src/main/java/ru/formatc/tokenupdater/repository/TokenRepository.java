package ru.formatc.tokenupdater.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.formatc.tokenupdater.model.Token;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
    Token findTopByOrderByIdDesc();

}
