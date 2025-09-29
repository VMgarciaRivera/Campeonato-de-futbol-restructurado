package com.campeonato.application.port.in;

// Puerto de entrada: define el caso de uso para registrar un equipo en el campeonato.
public interface RegisterTeamUseCase {
    void registerTeam(TeamDTO command);
}

