
package com.example.ems.service;

import com.example.ems.entity.SysUser;
import com.example.ems.mapper.SysUserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class SysUserServiceTest {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Test
    void createAdmin() {
        sysUserService.createAdmin("admin", "123456");

        SysUser sysUser = sysUserMapper.findByUsername("admin");

        String rawPassword = "123456";

        assertNotNull(sysUser);
        assertEquals("ADMIN", sysUser.getRole());
        assertEquals(1, sysUser.getStatus());
        assertNotEquals(rawPassword, sysUser.getPassword());
        assertTrue(passwordEncoder.matches(
                rawPassword,
                sysUser.getPassword()
        ));
    }
    @Test
    void createUser() {
        sysUserService.createUser("user", "123456");
        SysUser sysUser = sysUserMapper.findByUsername("user");
        assertNotNull(sysUser);
        assertEquals("USER", sysUser.getRole());
        assertNotEquals("123456", sysUser.getPassword());
        assertTrue(passwordEncoder.matches("123456", sysUser.getPassword()));
    }
    @Test
    void generatePassword() {
        System.out.println(passwordEncoder.encode("123456"));
    }
}
