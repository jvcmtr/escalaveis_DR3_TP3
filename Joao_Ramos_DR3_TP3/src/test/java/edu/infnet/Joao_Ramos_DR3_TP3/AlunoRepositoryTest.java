package edu.infnet.Joao_Ramos_DR3_TP3;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import edu.infnet.Joao_Ramos_DR3_TP3.entity.Aluno;
import edu.infnet.Joao_Ramos_DR3_TP3.repository.AlunoRepository;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository repo;

    @Test
    void deveSalvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("João Ramos");
        aluno.setIdade(24);
        aluno.setCurso("Eng. Softwares Escalaveis");
        aluno.setCpf("000.000.000-00");

        Aluno salvo = repo.save(aluno);

        assertNotNull(salvo.getId());
    }
}