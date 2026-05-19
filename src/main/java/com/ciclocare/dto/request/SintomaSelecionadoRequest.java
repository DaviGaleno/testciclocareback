package com.ciclocare.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SintomaSelecionadoRequest {

    @NotBlank(message = "Categoria e obrigatoria")
    private String categoria;

    @NotBlank(message = "Nome do sintoma e obrigatorio")
    private String nome;
}
