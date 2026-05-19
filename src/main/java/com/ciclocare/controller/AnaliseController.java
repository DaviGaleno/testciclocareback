package com.ciclocare.controller;

import com.ciclocare.dto.response.ApiResponse;
import com.ciclocare.service.AnaliseService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/analises")
@RequiredArgsConstructor
public class AnaliseController {

    private final AnaliseService service;

    @GetMapping("/resumo")
    public ResponseEntity<ApiResponse> resumo(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim
    ) {
        var resumo = service.resumo(authentication.getName(), inicio, fim);
        return ResponseEntity.ok(ApiResponse.sucesso("Resumo de analises", resumo));
    }
}
