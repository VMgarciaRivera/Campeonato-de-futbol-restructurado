package com.campeonato.application.port.out;

import com.campeonato.domain.model.Match;
import java.util.Optional;
import java.util.List;

// Puerto de salida: acceso a persistencia de partidos.
public interface MatchRepository {
    void save(Match match);
    Optional<Match> findById(Long matchId);
    List<Match> findAll();
}

