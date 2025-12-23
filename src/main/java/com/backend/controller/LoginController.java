package com.backend.controller;

import com.backend.dto.LoginDto;
import com.backend.domain.user.User;
import lombok.RequiredArgsConstructor;
import com.backend.service.LoginService;
import com.backend.Repository.UserRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Tag(name = "Auth API", description = "인증")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder; // 암호화 도구 주입

    @PostMapping("/join")
    public String join(@RequestBody User user) {
        loginService.register(user); // 비번 암호화와 저장은 서비스가 알아서 함
        return "가입 완료";
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto login) {
        if (loginService.login(login)) {
            return ResponseEntity.ok("로그인 성공");
        }
        return ResponseEntity.status(401).body("아이디 또는 비밀번호가 틀렸습니다.");
    }
}
