package sup.tech.springsecuritysuptech;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestControlller {

    @GetMapping("home")
    public String home() {
        return "Home page";
    }

    @GetMapping("admin")
    public String admin() {
        return "Admin page";
    }

    @GetMapping("user")
    public  String user() {
        return "User page";
    }
}
