package edu.infnet.Joao_Ramos_DR3_TP3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.infnet.Joao_Ramos_DR3_TP3.entity.TestePerformance;
import edu.infnet.Joao_Ramos_DR3_TP3.service.TestePerformanceService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/tp")
public class TestePerformanceController {

    private final TestePerformanceService service;

    public TestePerformanceController(TestePerformanceService service) {
        this.service = service;
    }

    @GetMapping
    public Iterable<TestePerformance> listar() {
        return service.listar();
    }

    @PostMapping
    public TestePerformance criar(@RequestBody @Valid TestePerformance tp) {
        return service.salvar(tp);
    }
}

