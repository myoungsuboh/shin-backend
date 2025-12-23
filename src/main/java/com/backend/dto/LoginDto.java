package com.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDto {
    @Schema(description = "아이디", example = "admin")
    private String userId;

    @Schema(description = "비밀번호", example = "admin")
    private String password;
}
