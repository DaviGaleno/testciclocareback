package com.ciclocare.service;

import com.ciclocare.dto.response.RegistroMenstruacaoResponse;
import com.ciclocare.entity.RegistroMenstruacao;
import com.ciclocare.entity.Usuario;
import com.ciclocare.repository.RegistroMenstruacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistroMenstruacaoService {

    private final RegistroMenstruacaoRepository repository;
    private final UsuarioService usuarioService;

    @Transactional
    public RegistroMenstruacaoResponse marcar(String email, LocalDate data) {
        Usuario usuario = usuarioService.buscarPorEmail(email);

        RegistroMenstruacao registro = repository
                .findByUsuarioAndData(usuario, data)
                .orElseGet(() -> repository.save(
                        RegistroMenstruacao.builder()
                                .usuario(usuario)
                                .data(data)
                                .build()
                ));

        return mapToResponse(registro);
    }

    @Transactional
    public void desmarcar(String email, LocalDate data) {
        Usuario usuario = usuarioService.buscarPorEmail(email);
        repository.deleteByUsuarioAndData(usuario, data);
    }

    public List<RegistroMenstruacaoResponse> listar(String email, LocalDate inicio, LocalDate fim) {
        Usuario usuario = usuarioService.buscarPorEmail(email);

        return repository
                .findByUsuarioAndDataBetweenOrderByDataAsc(usuario, inicio, fim)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private RegistroMenstruacaoResponse mapToResponse(RegistroMenstruacao registro) {
        return RegistroMenstruacaoResponse.builder()
                .id(registro.getId())
                .data(registro.getData())
                .build();
    }
}
