package com.example.mangastu;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Manga Stu AI");
        model.addAttribute("projects", new String[] {
                "Project Alpha", "Project Beta", "Project Gamma"
        });
        return "index";
    }
}
