package dio.web.api.controller;


import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
    public String welcome(){
        return "Welcome to My Spring Boot Web API";
    }
}
