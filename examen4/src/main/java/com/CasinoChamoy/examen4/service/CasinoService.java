package com.CasinoChamoy.examen4.service;

import com.CasinoChamoy.examen4.entity.*;
import com.CasinoChamoy.examen4.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class CasinoService {
    
    @Autowired
    private JugadorRepository jugadorRepository;
    
    @Autowired
    private PartidaRepository partidaRepository;
    
    @Autowired
    private TiroRepository tiroRepository;
    
    private Random random = new Random();
    
    // 1. Iniciar Partida
    public Partida iniciarPartida(Long jugadorId, double apuesta) {
        Jugador jugador = jugadorRepository.findById(jugadorId).orElse(null);
        
        if (jugador == null) {
            throw new RuntimeException("Jugador no existe");
        }
        if (!jugador.isActivo()) {
            throw new RuntimeException("Jugador no activo");
        }
        if (jugador.getSaldo() < apuesta) {
            throw new RuntimeException("Saldo insuficiente");
        }
        
        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);
        
        Partida partida = new Partida();
        partida.setFecha(LocalDateTime.now());
        partida.setEstado("EN_JUEGO");
        partida.setApuesta(apuesta);
        partida.setJugador(jugador);
        
        return partidaRepository.save(partida);
    }
    
    // 2. Realizar Tiro
    public Tiro realizarTiro(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId).orElse(null);
        
        if (partida == null) {
            throw new RuntimeException("Partida no existe");
        }
        if (!partida.getEstado().equals("EN_JUEGO")) {
            throw new RuntimeException("Partida no esta en juego");
        }
        
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;
        
        boolean gano = false;
        
        if (suma == 7 || suma == 11) {
            gano = true;
            partida.setEstado("FINALIZADA");
            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepository.save(jugador);
        } 
        else if (suma == 2 || suma == 3 || suma == 12) {
            gano = false;
            partida.setEstado("FINALIZADA");
        }
        else {
            gano = false;
        }
        
        partidaRepository.save(partida);
        
        Tiro tiro = new Tiro(partida, dado1, dado2, suma, gano);
        return tiroRepository.save(tiro);
    }
    
    // 3. Finalizar Partida Manual
    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId).orElse(null);
        
        if (partida == null) {
            throw new RuntimeException("Partida no existe");
        }
        
        partida.setEstado("FINALIZADA");
        return partidaRepository.save(partida);
    }
    
    // 4. Recargar Saldo
    public Jugador recargarSaldo(Long jugadorId, double monto) {
        Jugador jugador = jugadorRepository.findById(jugadorId).orElse(null);
        
        if (jugador == null) {
            throw new RuntimeException("Jugador no existe");
        }
        
        jugador.setSaldo(jugador.getSaldo() + monto);
        return jugadorRepository.save(jugador);
    }
    
    // 5. Historial de Partidas
    public List<Partida> obtenerHistorialPartidas(Long jugadorId) {
        return partidaRepository.findByJugadorId(jugadorId);
    }
}