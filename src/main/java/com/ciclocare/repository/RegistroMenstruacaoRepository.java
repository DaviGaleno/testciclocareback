package com.ciclocare.repository;

import com.ciclocare.entity.RegistroMenstruacao;
import com.ciclocare.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegistroMenstruacaoRepository extends JpaRepository<RegistroMenstruacao, UUID> {

    Optional<RegistroMenstruacao> findByUsuarioAndData(Usuario usuario, LocalDate data);

    List<RegistroMenstruacao> findByUsuarioAndDataBetweenOrderByDataAsc(
            Usuario usuario,
            LocalDate inicio,
            LocalDate fim
    );

    long countByUsuarioAndDataBetween(Usuario usuario, LocalDate inicio, LocalDate fim);

    void deleteByUsuarioAndData(Usuario usuario, LocalDate data);
}
