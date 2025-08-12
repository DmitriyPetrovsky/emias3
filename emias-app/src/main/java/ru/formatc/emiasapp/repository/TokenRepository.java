package ru.formatc.emiasapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.formatc.emiasapp.model.TokenEntity;

@Repository
public interface TokenRepository extends JpaRepository<TokenEntity, Long> {
    TokenEntity findTopByOrderByIdDesc();

}
