package com.campeonato.application.port.in;

// Puerto de entrada: define el caso de uso para agendar un partido en el campeonato.
public interface ScheduleMatchUseCase {
    void scheduleMatch(MatchDTO command);
}

