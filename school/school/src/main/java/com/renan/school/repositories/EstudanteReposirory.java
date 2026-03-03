package com.renan.school.repositories;

import com.renan.school.models.EstudanteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudanteReposirory extends JpaRepository<EstudanteModel, Long> {
}
