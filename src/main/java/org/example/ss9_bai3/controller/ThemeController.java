package com.yourpackage.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        String safeTheme = "light";
        if ("dark".equals(theme)) {
            safeTheme = "dark";
        }

        Cookie cookie = new Cookie("theme", safeTheme);
        cookie.setMaxAge(30 * 24 * 60 * 60);
        cookie.setHttpOnly(true);
        cookie.setPath("/");

        response.addCookie(cookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "theme", required = false, defaultValue = "light") String theme,
            Model model) {

        String safeTheme = "light";
        if ("dark".equals(theme)) {
            safeTheme = "dark";
        }

        model.addAttribute("theme", safeTheme);

        if ("dark".equals(safeTheme)) {
            model.addAttribute("themeText", "Dark Mode");
        } else {
            model.addAttribute("themeText", "Light Mode");
        }

        return "home-page";
    }
}