package com.backend.service;

import com.backend.domain.user.User;
import com.backend.dto.LoginDto;
import com.backend.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder; // 암호화 도구 주입

    @Transactional
    public void register(User user) {
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        userRepository.save(user);
    }

    public boolean login(LoginDto loginDto) {
        // 1. Repository를 통해 DB에서 유저 정보를 가져온다 (창고 뒤지기)
        return userRepository.findByUserId(loginDto.getUserId())
                .map(user -> {
                    // 2. 입력받은 비번과 DB의 암호화된 비번을 비교한다 (이것이 서비스 로직!)
                    return passwordEncoder.matches(loginDto.getPassword(), user.getPassword());
                })
                .orElse(false); // 유저가 없으면 실패
    }
}
