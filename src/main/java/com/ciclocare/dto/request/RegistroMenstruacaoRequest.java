package com.ciclocare.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroMenstruacaoRequest {

    @NotNull(message = "Data e obrigatoria")
    private LocalDate data;
}
