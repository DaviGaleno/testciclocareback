package com.ciclocare.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnaliseResumoResponse {
    private Long diasMenstruada;
    private Long totalSintomasRegistrados;
    private String humorPredominante;
    private List<ItemContagemResponse> sintomasMaisFrequentes;
    private String resumoSintomas;
}
