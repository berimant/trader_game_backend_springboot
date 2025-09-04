package dev.mystogan.trader.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.mystogan.trader.model.Trader;


public interface TraderRepository extends JpaRepository<Trader, Long>{
    Optional<Trader> findByUsername(String username);
}
