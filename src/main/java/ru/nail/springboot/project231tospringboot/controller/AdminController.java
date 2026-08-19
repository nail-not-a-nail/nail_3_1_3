package ru.nail.springboot.project231tospringboot.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.nail.springboot.project231tospringboot.models.User;
import ru.nail.springboot.project231tospringboot.service.RoleService;
import ru.nail.springboot.project231tospringboot.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping
    public String adminPage(@AuthenticationPrincipal User currentUser, ModelMap model) {
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("users", userService.getAll());
        model.addAttribute("allRoles", roleService.getAll());
        model.addAttribute("newUser", new User());
        model.addAttribute("viewMode", "admin");
        model.addAttribute("isAdmin", true);
        return "main";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/admin";
    }

    @PostMapping("/create")
    public String createUser(@ModelAttribute("newUser") User user,
                             @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {
        user.setRoles(userService.getRolesByIds(roleIds));

        if (user.getUsername() == null || user.getUsername().isBlank()) {
            user.setUsername(user.getName());
        }

        userService.createUser(user);
        return "redirect:/admin";
    }

    @PostMapping("/update")
    public String updateUser(@ModelAttribute("user") User user,
                             @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {
        user.setRoles(userService.getRolesByIds(roleIds));
        userService.updateUser(user);
        return "redirect:/admin";
    }
}
