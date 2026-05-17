package com.hospital.hospital.repositories;

import com.hospital.hospital.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    // Filtrar por especialidad (para el query param ?especialidad=)
    List<Medico> findByEspecialidadContainingIgnoreCase(String especialidad);

    // Filtrar por nombre
    List<Medico> findByNombreContainingIgnoreCase(String nombre);
}
