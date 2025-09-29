package com.campeonato.infrastructure.adapter.out;

import com.campeonato.application.port.out.MatchRepository;
import com.campeonato.domain.model.Match;

// Adaptador de salida: implementa el repositorio de partidos con una tecnología concreta (ej. JPA).
public class JpaMatchRepository implements MatchRepository {
    @Override
    public void save(Match match) {
        // Aquí se mapearía Match -> MatchEntity y se guardaría en base de datos.
    }

    @Override
    public java.util.Optional<Match> findById(Long matchId) {
        // Aquí se haría la consulta a la base de datos y se mapearía MatchEntity -> Match.
        return java.util.Optional.empty();
    }

    @Override
    public java.util.List<Match> findAll() {
        // Aquí se devolvería la lista de partidos desde la base de datos.
        return java.util.Collections.emptyList();
    }
}

