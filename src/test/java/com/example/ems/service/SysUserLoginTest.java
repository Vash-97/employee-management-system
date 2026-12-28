
package com.example.ems.service;

import com.example.ems.dto.LoginDTO;
import com.example.ems.dto.LoginResponseDTO;
import com.example.ems.entity.SysUser;
import com.example.ems.exception.BusinessException;
import com.example.ems.mapper.SysUserMapper;
import com.example.ems.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SysUserLoginTest {

    @Mock
    private SysUserMapper sysUserMapper;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    private SysUserService sysUserService;
    private JwtUtil jwtUtil;
    private SysUser user;

    @BeforeEach
    void setUp() {
        sysUserService = new SysUserService(
                sysUserMapper,
                passwordEncoder,
                jwtUtil
        );

        user = new SysUser();
        user.setId(2L);
        user.setUsername("admin");
        user.setPassword(passwordEncoder.encode("123456"));
        user.setRole("ADMIN");
        user.setStatus(1);
    }

    @Test
    void loginSuccess() {
        when(sysUserMapper.findByUsername("admin"))
                .thenReturn(user);

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setUsername("admin");
        loginDTO.setPassword("123456");

        LoginResponseDTO response =
                sysUserService.login(loginDTO);

        assertEquals(2L, response.getId());
        assertEquals("admin", response.getUsername());
        assertEquals("ADMIN", response.getRole());

        verify(sysUserMapper).findByUsername("admin");
    }

    @Test
    void passwordError() {
        when(sysUserMapper.findByUsername("admin"))
                .thenReturn(user);

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setUsername("admin");
        loginDTO.setPassword("wrongPassword");

        assertThrows(
                BusinessException.class,
                () -> sysUserService.login(loginDTO)
        );
    }

    @Test
    void accountDisabled() {
        user.setStatus(0);

        when(sysUserMapper.findByUsername("admin"))
                .thenReturn(user);

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setUsername("admin");
        loginDTO.setPassword("123456");

        assertThrows(
                BusinessException.class,
                () -> sysUserService.login(loginDTO)
        );
    }
}
