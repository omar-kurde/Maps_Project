package com.example.demo.Objects.Responses;

import com.example.demo.Sessions.InMemorySessionRepository;
import com.example.demo.Sessions.RoutingSession;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

public class StartRoutingResponse {

    public StartRoutingResponse(){
    }

    public Map<String , Object> GetRespons(RoutingSession session){

        Map<String , Object> response = new RoutingResponse(session.getGraph()).GetResponse(session.getRoute());
        response.put("sessionId", session.getSessionId());
        return response;
    }
}
