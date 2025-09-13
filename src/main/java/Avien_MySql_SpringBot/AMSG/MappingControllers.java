package Avien_MySql_SpringBot.AMSG;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MappingControllers {
    @GetMapping("/")   // root URL mapping
    public String hello() {
        return "Hello, Sudhan 🚀! Your Spring Boot app is working!";
    }
}
