package org.example.login_logic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// 페이지 이동 전용 컨트롤러
@Controller
public class PageController {

    // 첫 화면 -> 로그인 페이지
    @GetMapping("/")
    public String loginPage() {
        // templates/login.html 로 이동
        return "login";
    }

    // 캐릭터 생성 페이지
    @GetMapping("/character-create-page")
    public String characterCreatePage() {
        // templates/character-create.html 로 이동
        return "character-create";
    }

    // 메인 게임 페이지
    @GetMapping("/main-page")
    public String mainPage() {
        // templates/main.html 로 이동
        return "main";
    }
}