package com.example.demo.Sessions;
import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;
@Repository
public class InMemorySessionRepository implements SessionRepository {
    private ConcurrentHashMap<String, RoutingSession> sessions = new ConcurrentHashMap<>();

    @Override
    public RoutingSession createSession(){
        return new RoutingSession();
    }

    @Override
    public RoutingSession getSession(String sessionId) {
        return sessions.get(sessionId);
    }
    @Override
    public void deleteSession(String sessionId) {
        sessions.remove(sessionId);
    }

    @Override
    public void updateSession(RoutingSession session) {
        sessions.put(session.getSessionId(), session);
    }
}
