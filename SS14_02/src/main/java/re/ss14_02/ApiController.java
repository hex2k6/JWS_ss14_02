package re.ss14_02;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/api/auth/register")
    public String register() {
        return "Register API - Public";
    }

    @GetMapping("/api/auth/login")
    public String login() {
        return "Login API - Public";
    }

    @GetMapping("/api/customer")
    public String customerApi() {
        return "Protected Customer API";
    }
}