package edu.infnet.Joao_Ramos_DR3_TP3.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import lombok.Data;

@Data
@Table("alunos")
public class Aluno {
    @Id
    private Long id;
    private String nome;
    private Integer idade;
    private String curso;
    private String cpf;
}

