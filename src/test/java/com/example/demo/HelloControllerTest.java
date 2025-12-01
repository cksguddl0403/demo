package com.example.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class) // 1. 웹 계층 테스트 전용 어노테이션
class HelloControllerTest {

    @Autowired
    private MockMvc mvc; // 2. 서버를 띄우지 않고 HTTP 요청을 흉내 내는 객체

    @Test
    @DisplayName("일반적인 경우인 Hello, World!는 테스트한다 (커버리지 확보)")
    void hello_default() throws Exception {
        // given & when
        mvc.perform(get("/hello")) // 파라미터 없이 호출 -> "admin" 분기를 타지 않음
                // then
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, World!"));
    }
}