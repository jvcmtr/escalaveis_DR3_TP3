CREATE TABLE IF NOT EXISTS alunos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    idade INT,
    curso VARCHAR(255),
    cpf VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS testePerformance (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    enunciado VARCHAR(255),
    linkRepositorio VARCHAR(255),
    alunoId INT,
    CONSTRAINT fk_aluno FOREIGN KEY (alunoId) REFERENCES alunos(id)
);