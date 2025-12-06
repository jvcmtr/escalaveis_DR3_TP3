package edu.infnet.Joao_Ramos_DR3_TP3.entity;


import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import lombok.Data;

@Data
@Table("testes_performance")
public class TestePerformance {
    @Id
    private Long id;
    private String nome;
    private String enunciado;
    private String linkRepositorio;
    private Long alunoId;
}
