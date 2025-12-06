package edu.infnet.Joao_Ramos_DR3_TP3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infnet.Joao_Ramos_DR3_TP3.entity.TestePerformance;
import edu.infnet.Joao_Ramos_DR3_TP3.repository.TestePerformanceRepository;

@Service
public class TestePerformanceService {

    @Autowired private TestePerformanceRepository repo;

    public Iterable<TestePerformance> listar() {
        return repo.findAll();
    }

    public TestePerformance salvar(TestePerformance tp) {
        return repo.save(tp);
    }
}

