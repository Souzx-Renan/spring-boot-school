package com.renan.school.controlles;

import com.renan.school.models.EstudanteModel;
import com.renan.school.services.EstudanteServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteServices estudanteServices;

    @GetMapping
    public List<EstudanteModel> findAll(){
        return estudanteServices.findAll();
    }

    @PostMapping
    public EstudanteModel criarEstudante(@RequestBody EstudanteModel estudanteModel){
        return estudanteServices.criarEstudante(estudanteModel);
    }

    @DeleteMapping("/{id}")
    public void deletarEstudante(@PathVariable Long id){
        estudanteServices.deletarEstudante(id);
    }

}
