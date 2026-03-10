package com.renan.school.controlles;

import com.renan.school.models.EstudanteModel;
import com.renan.school.services.EstudanteServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteServices estudanteServices;

    @GetMapping
    public  ResponseEntity <List<EstudanteModel>> findAll(){
        List<EstudanteModel> requeste = estudanteServices.findAll();
        return ResponseEntity.ok().body(requeste);
    }

    @PostMapping
    public ResponseEntity <EstudanteModel> criarEstudante(@RequestBody EstudanteModel estudanteModel){
        EstudanteModel requeste = estudanteServices.criarEstudante(estudanteModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(estudanteModel.getId()).toUri();
        return ResponseEntity.created(uri).body(requeste);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?>deletarEstudante(@PathVariable Long id){
        estudanteServices.deletarEstudante(id);
        return ResponseEntity.noContent().build();
    }

}
