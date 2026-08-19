package ru.nail.springboot.project231tospringboot.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.nail.springboot.project231tospringboot.models.User;

@Controller
public class UserController {

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("viewMode", "login");
        return "main";
    }

    @GetMapping("/user")
    public String userPage(@AuthenticationPrincipal User currentUser, Model model) {
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("viewMode", "user");
        boolean isAdmin = currentUser.getAuthorities().stream()
                .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
        model.addAttribute("isAdmin", isAdmin);
        return "main";
    }
}
