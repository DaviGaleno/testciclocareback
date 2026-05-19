package com.ciclocare.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroSintomaRequest {

    @NotNull(message = "Data e obrigatoria")
    private LocalDate data;

    private String observacao;

    @Valid
    @NotEmpty(message = "Selecione pelo menos um sintoma")
    private List<SintomaSelecionadoRequest> sintomas;
}
