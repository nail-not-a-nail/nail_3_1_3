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
import org.springframework.web.servlet.ModelAndView;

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
    public ModelAndView adminPage(@AuthenticationPrincipal User currentUser) {
        ModelAndView mav = new ModelAndView("main");
        mav.addObject("currentUser", currentUser);
        mav.addObject("users", userService.getAll());
        mav.addObject("allRoles", roleService.getAll());
        mav.addObject("newUser", new User());
        mav.addObject("viewMode", "admin");
        mav.addObject("isAdmin", true);
        return mav;
    }

    @PostMapping("/delete")
    public ModelAndView deleteUser(@RequestParam("id") Long id) {
        userService.deleteUser(id);
        return new ModelAndView("redirect:/admin");
    }

    @PostMapping("/create")
    public ModelAndView createUser(@ModelAttribute("newUser") User user,
                                   @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {
        user.setRoles(roleService.getRolesByIds(roleIds)); // после переноса метода
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            user.setUsername(user.getName());
        }
        userService.createUser(user);
        return new ModelAndView("redirect:/admin");
    }

    @PostMapping("/update")
    public ModelAndView updateUser(@ModelAttribute("user") User user,
                                   @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {
        user.setRoles(roleService.getRolesByIds(roleIds)); // после переноса метода
        userService.updateUser(user);
        return new ModelAndView("redirect:/admin");
    }

}
