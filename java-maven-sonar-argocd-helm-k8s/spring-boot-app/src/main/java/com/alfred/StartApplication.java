package com.alfred;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller
public class StartApplication {

    @GetMapping("/")
public String index(final Model model) {
    model.addAttribute("title", "My CI/CD Pipeline Project");
    model.addAttribute("msg", "A hands-on project exploring how to build, test, and deploy a Spring Boot application using DevOps tools.");
    return "index";
}

    public static void main(String[] args) {
        SpringApplication.run(StartApplication.class, args);
    }

}
