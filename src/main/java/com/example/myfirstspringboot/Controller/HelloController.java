package com.example.myfirstspringboot.Controller; // 这里的包名要改成你实际的包名

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/test")
    public String myLoop() {
        StringBuilder result = new StringBuilder();
        // 这就是你之前的循环逻辑
        for (int i = 1; i <= 5; i++) {
            result.append("这是第 ").append(i).append(" 次循环<br>");
        }
        return result.toString();
    }
}