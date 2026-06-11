package com.example.zapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.zapatillas.CustomUserDetailsService;
import com.example.zapatillas.model.Producto;
import com.example.zapatillas.repository.ProductoRepository;



@Controller
public class HomeController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @GetMapping("/")
    public String home(Model model,
                    @RequestParam(defaultValue = "0") int page) {

        Pageable pageable = PageRequest.of(page, 3); // 3 productos por página

        Page<Producto> productos =
                productoRepository.findAll(pageable);

        model.addAttribute("productos", productos);

        return "index";
}

    @PostMapping("/register")
    public String register(@RequestParam String name, @RequestParam String email, @RequestParam String password) {
        userDetailsService.addUser(name, email, password);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "/login";
    }
}
