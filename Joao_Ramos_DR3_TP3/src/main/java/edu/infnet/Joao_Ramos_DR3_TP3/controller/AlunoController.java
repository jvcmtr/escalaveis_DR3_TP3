package edu.infnet.Joao_Ramos_DR3_TP3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.infnet.Joao_Ramos_DR3_TP3.entity.Aluno;
import edu.infnet.Joao_Ramos_DR3_TP3.service.AlunoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    @Autowired private AlunoService service;

    @GetMapping
    public Iterable<Aluno> listar() {
        return service.listar();
    }

    @PostMapping
    public Aluno criar(@RequestBody @Valid Aluno aluno) {
        return service.salvar(aluno);
    }
}
