package syksy26.harjoitus1.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class Harjoitus1Controller {
    @RequestMapping("/index")
    public String showMainPage() {
        return "This is the main page";
    }

    @RequestMapping("/contact")
    public String showContactPage() {
        return "This is the contact page";
    }

    @RequestMapping("/hello")
    public String returnGreeting(
        @RequestParam (required=false, defaultValue="Moon") String location,
        @RequestParam (required=false, defaultValue="John") String name)
              {
        return "Welcome to " + location + " " + name + "!";
    } 
}
