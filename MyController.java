package com.example.Lab3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class MyController {
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("items", java.util.List.of(
                new Item(1L, "Laptop", "Powerful gaming laptop", 1500.0),
                new Item(2L, "Phone", "Latest smartphone", 900.0),
                new Item(3L, "Headphones", "Noise cancelling headphones", 200.0),
                new Item(4l, "Watch", "best watches", 400.0)
        ));
        return "index"; // ищет index.html в templates
    }
}
