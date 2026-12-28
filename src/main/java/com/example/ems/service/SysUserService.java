package com.example.ems.service;

import com.example.ems.dto.LoginDTO;
import com.example.ems.dto.LoginResponseDTO;
import com.example.ems.entity.SysUser;
import com.example.ems.exception.BusinessException;
import com.example.ems.mapper.SysUserMapper;
import com.example.ems.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SysUserService {
    private final SysUserMapper sysUserMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    public SysUserService(SysUserMapper sysUserMapper, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.sysUserMapper = sysUserMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public void createAdmin(String username, String rawPassword) {
        SysUser sysUser = new SysUser();

        sysUser.setUsername(username);
        sysUser.setPassword(passwordEncoder.encode(rawPassword));
        sysUser.setRole("ADMIN");
        sysUser.setStatus(1);

        int rows = sysUserMapper.insert(sysUser);

        if (rows == 0) {
            throw new RuntimeException("管理员账号创建失败");
        }
    }

    public LoginResponseDTO login(LoginDTO loginDTO) {
        SysUser sysUser = sysUserMapper.findByUsername(loginDTO.getUsername());
        if (sysUser == null) {
            throw new BusinessException("用户名或密码错误");
        }
        if (sysUser.getStatus() != 1) {
            throw new BusinessException("账号已被禁用");
        }
        if (!passwordEncoder.matches(loginDTO.getPassword(), sysUser.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }
        String token = jwtUtil.generateToken(
                sysUser.getId(),
                sysUser.getUsername(),
                sysUser.getRole()
        );
        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setId(sysUser.getId());
        loginResponseDTO.setUsername(sysUser.getUsername());
        loginResponseDTO.setRole(sysUser.getRole());
        loginResponseDTO.setToken(token);
        return loginResponseDTO;
    }

    public void createUser(String username, String rawPassword) {
        SysUser sysUser = new SysUser();
        sysUser.setUsername(username);
        sysUser.setPassword(passwordEncoder.encode(rawPassword));
        sysUser.setRole("USER");
        sysUser.setStatus(1);

        int rows = sysUserMapper.insert(sysUser);

        if (rows == 0) {
            throw new RuntimeException("用户创建失败");
        }
    }
}
