package com.renan.school.services;

import com.renan.school.models.EstudanteModel;
import com.renan.school.repositories.EstudanteReposirory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudanteServices {

    @Autowired
    private EstudanteReposirory estudanteReposirory;


    public List<EstudanteModel>findAll(){
        return estudanteReposirory.findAll();
    }


    public EstudanteModel criarEstudante(EstudanteModel estudanteModel){
        return estudanteReposirory.save(estudanteModel);
    }

    public void deletarEstudante(Long id){
        estudanteReposirory.deleteById(id);
    }


}
