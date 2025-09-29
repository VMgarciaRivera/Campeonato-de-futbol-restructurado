package com.campeonato.infrastructure.adapter.in;

import com.campeonato.application.port.in.RegisterTeamUseCase;

// Adaptador de entrada: recibe solicitudes externas (ej. API REST) y llama al caso de uso del dominio.
public class TeamController {
    private final RegisterTeamUseCase registerTeamUseCase;

    public TeamController(RegisterTeamUseCase registerTeamUseCase) {
        this.registerTeamUseCase = registerTeamUseCase;
    }

    // Aquí irían métodos expuestos como endpoints HTTP (ejemplo: POST /teams).
}

