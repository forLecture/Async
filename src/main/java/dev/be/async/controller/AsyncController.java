package dev.be.async.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.be.async.service.AsyncService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AsyncController {

    private final AsyncService asyncService;

    @GetMapping("/1")
    public String asyncCall1() {
        asyncService.asyncCall1();
        return "success";
    }

    @GetMapping("/2")
    public String asyncCall2() {
        asyncService.asyncCall2();
        return "fail";
    }

    @GetMapping("/3")
    public String asyncCall3() {
        asyncService.asyncCall3();
        return "fail";
    }
}
