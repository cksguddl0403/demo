package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {

        // [추가된 로직] 만약 이름이 "admin"이면 특별한 메시지 반환
        // -> 우리는 이 부분을 테스트하지 않을 예정입니다.
        if ("admin".equals(name)) {
            return "Admin page access granted!";
        }

        // 일반적인 경우
        return String.format("Hello, %s!", name);
    }
}