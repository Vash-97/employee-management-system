package com.example.ems.controller;
import com.example.ems.entity.Employee;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "游客") String name) {
        return "Hello " + name + "!";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "欢迎来到员工管理系统！";
    }

}
