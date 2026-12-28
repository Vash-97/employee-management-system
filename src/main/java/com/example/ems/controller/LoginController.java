package com.example.ems.controller;

import com.example.ems.common.Result;
import com.example.ems.dto.LoginDTO;
import com.example.ems.dto.LoginResponseDTO;
import com.example.ems.service.SysUserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class LoginController {
    private final SysUserService sysUserService;
    public LoginController(SysUserService sysUserService) {
        this.sysUserService = sysUserService;
    }
    @PostMapping("/login")
    public Result<LoginResponseDTO> login(@RequestBody @Valid LoginDTO loginDTO) {
        return Result.success(sysUserService.login(loginDTO));
    }
}
