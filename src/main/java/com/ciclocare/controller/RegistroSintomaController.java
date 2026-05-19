package com.ciclocare.controller;

import com.ciclocare.dto.request.RegistroSintomaRequest;
import com.ciclocare.dto.response.ApiResponse;
import com.ciclocare.service.RegistroSintomaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/sintomas")
@RequiredArgsConstructor
public class RegistroSintomaController {

    private final RegistroSintomaService service;

    @PostMapping
    public ResponseEntity<ApiResponse> registrar(
            Authentication authentication,
            @Valid @RequestBody RegistroSintomaRequest request
    ) {
        var registros = service.registrar(authentication.getName(), request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.sucesso("Sintomas registrados com sucesso", registros));
    }

    @GetMapping
    public ResponseEntity<ApiResponse> listar(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim
    ) {
        var registros = service.listar(authentication.getName(), inicio, fim);
        return ResponseEntity.ok(ApiResponse.sucesso("Registros de sintomas", registros));
    }
}
