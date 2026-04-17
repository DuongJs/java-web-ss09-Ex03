### Phan 1 - Bao cao phan tich (I/O) va Thiet ke giai phap

Cong cu su dung: Cookie

Ly do: Cookie duoc luu truc tiep tren trinh duyet cua nguoi dung va co the cau hinh thoi gian ton tai thong qua `maxAge`, phu hop voi yeu cau ghi nho trong 30 ngay ke ca khi da tat trinh duyet. Session khong phu hop trong truong hop nay vi du lieu session thuong se mat sau khi nguoi dung dong trinh duyet.

Chong XSS: Co the dat thuoc tinh `HttpOnly` cho Cookie de han che JavaScript truy cap `document.cookie`. Neu can tang them muc do an toan, co the ket hop them thuoc tinh `Secure` de Cookie chi duoc gui qua ket noi HTTPS.

---

### Phan 2 - Trien khai va Chong loi

```java
@PostMapping("/change-theme")
public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
    Cookie cookie = new Cookie("theme", theme);
    cookie.setMaxAge(60 * 60 * 24 * 30);
    cookie.setHttpOnly(true);
    cookie.setPath("/");
    response.addCookie(cookie);
    return "redirect:/";
}

@GetMapping("/")
public String home(@CookieValue(value = "theme", defaultValue = "light") String theme, Model model) {
    model.addAttribute("theme", theme);
    return "home";
}
```