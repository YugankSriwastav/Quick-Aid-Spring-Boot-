package Noob.Developers.quickaid_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public/testing")
public class testing {
    @GetMapping
    public String testing(){
        return "Everything is Okay";
    }
}
