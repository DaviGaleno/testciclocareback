package com.ciclocare.service;

import com.ciclocare.dto.response.AnaliseResumoResponse;
import com.ciclocare.dto.response.ItemContagemResponse;
import com.ciclocare.entity.RegistroSintoma;
import com.ciclocare.entity.Usuario;
import com.ciclocare.repository.RegistroMenstruacaoRepository;
import com.ciclocare.repository.RegistroSintomaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnaliseService {

    private final UsuarioService usuarioService;
    private final RegistroMenstruacaoRepository menstruacaoRepository;
    private final RegistroSintomaRepository sintomaRepository;

    public AnaliseResumoResponse resumo(String email, LocalDate inicio, LocalDate fim) {
        Usuario usuario = usuarioService.buscarPorEmail(email);
        long diasMenstruada = menstruacaoRepository.countByUsuarioAndDataBetween(usuario, inicio, fim);
        List<RegistroSintoma> registros =
                sintomaRepository.findByUsuarioAndDataBetweenOrderByDataDesc(usuario, inicio, fim);

        List<ItemContagemResponse> sintomasMaisFrequentes = contarPorNome(
                registros.stream()
                        .filter(registro -> !"humor".equalsIgnoreCase(registro.getCategoria()))
                        .toList()
        );

        String humorPredominante = contarPorNome(
                registros.stream()
                        .filter(registro -> "humor".equalsIgnoreCase(registro.getCategoria()))
                        .toList()
        ).stream().findFirst().map(ItemContagemResponse::getNome).orElse("Sem registros");

        String resumo = montarResumo(sintomasMaisFrequentes, registros.size());

        return AnaliseResumoResponse.builder()
                .diasMenstruada(diasMenstruada)
                .totalSintomasRegistrados((long) registros.size())
                .humorPredominante(humorPredominante)
                .sintomasMaisFrequentes(sintomasMaisFrequentes)
                .resumoSintomas(resumo)
                .build();
    }

    private List<ItemContagemResponse> contarPorNome(List<RegistroSintoma> registros) {
        return registros.stream()
                .collect(Collectors.groupingBy(RegistroSintoma::getNome, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
                .limit(5)
                .map(entry -> ItemContagemResponse.builder()
                        .nome(entry.getKey())
                        .quantidade(entry.getValue())
                        .build())
                .toList();
    }

    private String montarResumo(List<ItemContagemResponse> sintomasMaisFrequentes, int totalRegistros) {
        if (totalRegistros == 0) {
            return "Ainda nao ha registros suficientes para gerar uma analise.";
        }

        if (sintomasMaisFrequentes.isEmpty()) {
            return "Voce registrou dados no periodo, mas nenhum sintoma fisico foi selecionado.";
        }

        ItemContagemResponse principal = sintomasMaisFrequentes.get(0);
        return "Sintoma mais frequente: " + principal.getNome() +
                " (" + principal.getQuantidade() + " registros no periodo).";
    }
}
