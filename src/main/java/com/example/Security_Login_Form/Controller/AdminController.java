package com.example.Security_Login_Form.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @GetMapping("/panel")
    public String panel(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("title", "Admin");
        model.addAttribute("adminName", authentication.getName());
        model.addAttribute("message", "Chào mừng đến admin panel");
        return "/panel";
    }

    @GetMapping("/users")
    public String managerUser(Model model){
        model.addAttribute("title", "Hệ thống quản lý người dùng");
        return "/users";
    }

    @GetMapping("/settings")
    public String systemSettings(Model model) {
        model.addAttribute("title", "System Settings");
        model.addAttribute("message", "Cấu hình cài đặt toàn hệ thống tại đây.");
        return "/settings";
    }
}
