package com.example.demo.Controllers;

import com.example.demo.Objects.Requests.RouteRequest;
import com.example.demo.Services.RoutingService;
import com.example.demo.Sessions.InMemorySessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/routing")
public class RoutingController {

    private RoutingService routingService;

    public RoutingController(RoutingService routingService) {
        this.routingService = routingService;
    }

    @PostMapping
    public Map<String, Object> route(@RequestBody RouteRequest request) {
        return routingService.StartRouting(request);
    }

}
