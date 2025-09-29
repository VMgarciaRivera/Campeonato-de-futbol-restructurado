package com.campeonato.application.port.out;

import com.campeonato.domain.model.Team;
import java.util.Optional;
import java.util.List;

// Puerto de salida: acceso a persistencia de equipos.
// El dominio solo conoce esta interfaz, no la implementación técnica.
public interface TeamRepository {
    void save(Team team);
    Optional<Team> findByName(String teamName);
    List<Team> findAll();
}

