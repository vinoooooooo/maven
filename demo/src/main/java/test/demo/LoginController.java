package test.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController<string> {
@GetMapping("/")
public String loginPage(){
    return "login.html";
}


}
