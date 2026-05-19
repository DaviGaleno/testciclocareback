package com.ciclocare.service;

import com.ciclocare.dto.request.RegistroSintomaRequest;
import com.ciclocare.dto.response.RegistroSintomaResponse;
import com.ciclocare.entity.RegistroSintoma;
import com.ciclocare.entity.Usuario;
import com.ciclocare.repository.RegistroSintomaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistroSintomaService {

    private final RegistroSintomaRepository repository;
    private final UsuarioService usuarioService;

    @Transactional
    public List<RegistroSintomaResponse> registrar(String email, RegistroSintomaRequest request) {
        Usuario usuario = usuarioService.buscarPorEmail(email);

        List<RegistroSintoma> registros = request.getSintomas()
                .stream()
                .map(sintoma -> RegistroSintoma.builder()
                        .usuario(usuario)
                        .data(request.getData())
                        .categoria(sintoma.getCategoria())
                        .nome(sintoma.getNome())
                        .observacao(request.getObservacao())
                        .build())
                .map(repository::save)
                .toList();

        return registros.stream().map(this::mapToResponse).toList();
    }

    public List<RegistroSintomaResponse> listar(String email, LocalDate inicio, LocalDate fim) {
        Usuario usuario = usuarioService.buscarPorEmail(email);

        return repository
                .findByUsuarioAndDataBetweenOrderByDataDesc(usuario, inicio, fim)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private RegistroSintomaResponse mapToResponse(RegistroSintoma registro) {
        return RegistroSintomaResponse.builder()
                .id(registro.getId())
                .data(registro.getData())
                .categoria(registro.getCategoria())
                .nome(registro.getNome())
                .observacao(registro.getObservacao())
                .build();
    }
}
