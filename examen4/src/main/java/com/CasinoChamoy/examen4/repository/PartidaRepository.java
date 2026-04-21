package com.CasinoChamoy.examen4.repository;

import com.CasinoChamoy.examen4.entity.Partida;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida, Long> {
    List<Partida> findByJugadorId(Long jugadorId);
}