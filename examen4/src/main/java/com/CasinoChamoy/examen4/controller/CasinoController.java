package com.CasinoChamoy.examen4.controller;

import com.CasinoChamoy.examen4.dto.IniciarPartidaDTO;
import com.CasinoChamoy.examen4.dto.RecargarSaldoDTO;
import com.CasinoChamoy.examen4.entity.Partida;
import com.CasinoChamoy.examen4.entity.Tiro;
import com.CasinoChamoy.examen4.entity.Jugador;
import com.CasinoChamoy.examen4.service.CasinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class CasinoController {
    
    @Autowired
    private CasinoService casinoService;
    
    @PostMapping("/iniciarPartida")
    public Partida iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        return casinoService.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }
    
    @PostMapping("/realizarTiro/{partidaId}")
    public Tiro realizarTiro(@PathVariable Long partidaId) {
        return casinoService.realizarTiro(partidaId);
    }
    
    @PutMapping("/finalizarPartida/{partidaId}")
    public Partida finalizarPartida(@PathVariable Long partidaId) {
        return casinoService.finalizarPartidaManual(partidaId);
    }
    
    @PutMapping("/recargarSaldo/{jugadorId}")
    public Jugador recargarSaldo(@PathVariable Long jugadorId, @RequestBody RecargarSaldoDTO dto) {
        return casinoService.recargarSaldo(jugadorId, dto.getMonto());
    }
    
    @GetMapping("/historial/{jugadorId}")
    public List<Partida> getHistorial(@PathVariable Long jugadorId) {
        return casinoService.obtenerHistorialPartidas(jugadorId);
    }
}