package com.aegirxcare.aegirxcaregmao.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gmao")
public class GmaoController {

    public record GmaoStatusResponse(String service, String status) {}

    public record GmaoHealthResponse(String status, String service) {}

    @GetMapping({"", "/"})
    public GmaoStatusResponse getStatus() {
        return new GmaoStatusResponse("gmao", "ready");
    }

    @GetMapping("/health")
    public GmaoHealthResponse getHealth() {
        return new GmaoHealthResponse("UP", "gmao");
    }
}