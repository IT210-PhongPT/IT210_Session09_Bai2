package com.re.session09_bai02.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(
            @CookieValue(
                    value = "guest_name",
                    required = false,          // Không bắt buộc phải có cookie
                    defaultValue = "Khách lạ" // Tự động gán nếu cookie chưa tồn tại
            ) String guestName,
            Model model) {

        if (guestName.equals("Khách lạ")) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }

        return "home-page";
    }
}