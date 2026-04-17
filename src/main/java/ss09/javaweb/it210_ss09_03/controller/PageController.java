package ss09.javaweb.it210_ss09_03.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Controller
@RequestMapping("/home")
public class PageController implements WebMvcConfigurer {
    @PostMapping("/changeTheme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {
        // Luu lua chon giao dien bang cookie de trinh duyet co the nho lai.
        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(7 * 24 * 690 * 60);
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
        return "redirect:/";
    }

    @GetMapping("/")
    public String home(@CookieValue(value = "theme",
            defaultValue = "light") String theme,
                       Model model) {
        // Dua theme hien tai ra view de giao dien hien thi dung mau da chon.
        model.addAttribute("theme", theme);
        return "home";
    }
}