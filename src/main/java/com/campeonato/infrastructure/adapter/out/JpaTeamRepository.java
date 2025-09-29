package com.campeonato.infrastructure.adapter.out;

import com.campeonato.application.port.out.TeamRepository;
import com.campeonato.domain.model.Team;

// Adaptador de salida: implementa el repositorio con una tecnología concreta (ej. JPA).
public class JpaTeamRepository implements TeamRepository {
    @Override
    public void save(Team team) {
        // Aquí se mapearía Team -> TeamEntity y se guardaría en base de datos.
    }

    @Override
    public java.util.Optional<Team> findByName(String teamName) {
        // Aquí se haría la consulta a la base de datos y se mapearía TeamEntity -> Team.
        return java.util.Optional.empty();
    }

    @Override
    public java.util.List<Team> findAll() {
        // Aquí se devolvería la lista de equipos desde la base de datos.
        return java.util.Collections.emptyList();
    }
}

