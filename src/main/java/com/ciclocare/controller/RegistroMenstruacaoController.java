package com.ciclocare.controller;

import com.ciclocare.dto.request.RegistroMenstruacaoRequest;
import com.ciclocare.dto.response.ApiResponse;
import com.ciclocare.service.RegistroMenstruacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/menstruacoes")
@RequiredArgsConstructor
public class RegistroMenstruacaoController {

    private final RegistroMenstruacaoService service;

    @PostMapping
    public ResponseEntity<ApiResponse> marcar(
            Authentication authentication,
            @Valid @RequestBody RegistroMenstruacaoRequest request
    ) {
        var registro = service.marcar(authentication.getName(), request.getData());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.sucesso("Dia de menstruacao registrado", registro));
    }

    @GetMapping
    public ResponseEntity<ApiResponse> listar(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim
    ) {
        var registros = service.listar(authentication.getName(), inicio, fim);
        return ResponseEntity.ok(ApiResponse.sucesso("Registros de menstruacao", registros));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse> desmarcar(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data
    ) {
        service.desmarcar(authentication.getName(), data);
        return ResponseEntity.ok(ApiResponse.sucesso("Dia de menstruacao removido"));
    }
}
