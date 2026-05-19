package com.ciclocare.repository;

import com.ciclocare.entity.RegistroSintoma;
import com.ciclocare.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface RegistroSintomaRepository extends JpaRepository<RegistroSintoma, UUID> {

    List<RegistroSintoma> findByUsuarioAndDataBetweenOrderByDataDesc(
            Usuario usuario,
            LocalDate inicio,
            LocalDate fim
    );

    long countByUsuarioAndDataBetween(Usuario usuario, LocalDate inicio, LocalDate fim);
}
