package fr.wijin.spring.mvc.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    @GetMapping("/test")
    public String testThymeleaf(Model model) {
        model.addAttribute("titre", "Mon memo Thymeleaf");
        model.addAttribute("maliste", List.of("un", "deux", "trois"));
        return "thymeleaf";
    }

}
