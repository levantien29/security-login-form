package com.example.Security_Login_Form.Controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    //trang chủ
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Chào mừng đến với spring security demo");
        model.addAttribute("message", "Ai cũng có thể truy cập trang này");
        return "index";
    }

    @GetMapping("/home")
    public String home(){
        return "redirect:/";
    }

    //login
    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            @RequestParam(value = "expired", required = false) String expired,
            Model model){
        model.addAttribute("title", "Login - Spring Security Demo");
        if (error != null) {
            model.addAttribute("errorMessage", "Sai tài khoản hoặc mật khẩu !");
        }
        if (logout != null) {
            model.addAttribute("logoutMessage", "Bạn đã đăng xuất thành công");
        }
        if (expired != null) {
            model.addAttribute("expiredMessage", "Phiên của bạn đã hết hạn. Vui lòng đăng nhập lại");
        }
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("title", "Dashboard - Spring Security Demo");
        model.addAttribute("username", auth.getName());
        model.addAttribute("authorities", auth.getAuthorities());
        model.addAttribute("authenticated", auth.isAuthenticated());
        model.addAttribute("sessionId", session.getId());
        return "dashboard";
    }

    @GetMapping("/access_denied")
    public String accessDenied(Model model){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("Title", "Access Denied - Spring Security Demo");
        model.addAttribute("Username", auth != null ? auth.getName() : "Anonymous");
        model.addAttribute("Message", "Bạn không đủ quyền truy cập !");
        return "access_denied";
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        model.addAttribute("title", "User Profile");
        model.addAttribute("username", authentication.getName());
        model.addAttribute("authorities", authentication.getAuthorities());
        model.addAttribute("authenticated", authentication.isAuthenticated());
        return "profile";
    }

    @GetMapping("/manager/dashboard")
    public String managerDashboard(Model model){
        model.addAttribute("title", "Dashboard - Spring Security Demo");
        model.addAttribute("message", "Chào mừng đến trang manager");
        return "manager/dashboard";
    }
}
