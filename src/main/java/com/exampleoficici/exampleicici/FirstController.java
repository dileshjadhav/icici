package com.exampleoficici.exampleicici;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class FirstController {
    
    @RequestMapping("/welcome")
    String welcome(){
        System.out.println("this is inbult method");
        return "welcome.html";
    }
}
