package com.sige.app.repository;

import com.sige.app.model.Ingresso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IngressoRepository extends JpaRepository<Ingresso, Long> {
    Optional<Ingresso> findByCodigo(String codigo);
}
