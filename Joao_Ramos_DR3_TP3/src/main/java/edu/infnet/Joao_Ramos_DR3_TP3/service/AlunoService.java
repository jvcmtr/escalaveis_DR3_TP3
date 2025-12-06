package edu.infnet.Joao_Ramos_DR3_TP3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infnet.Joao_Ramos_DR3_TP3.entity.Aluno;
import edu.infnet.Joao_Ramos_DR3_TP3.repository.AlunoRepository;

@Service
public class AlunoService {
    
    @Autowired private AlunoRepository repo;

    public Iterable<Aluno> listar() {
        return repo.findAll();
    }

    public Aluno salvar(Aluno aluno) {
        return repo.save(aluno);
    }
}

