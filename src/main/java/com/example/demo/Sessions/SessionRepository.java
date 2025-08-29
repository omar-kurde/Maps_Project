package com.example.demo.Sessions;

public interface SessionRepository {
    RoutingSession createSession();
    RoutingSession getSession(String sessionId);
    void deleteSession(String sessionId);
    void updateSession(RoutingSession session);

}
