package com.example.demo.RoutingEngineInterface;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class front {
    @GetMapping("/")
    public String mainpage(){
        return "main";
    }

}
