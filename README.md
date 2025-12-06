# escalaveis_DR3_TP3


# Rodando a aplicação:
1. Rode o banco de dados postgress no docker
    ```
    docker run --name pg_dr3_tp3_db -e POSTGRES_PASSWORD=12345678 -e POSTGRES_DB=joao_ramos_dr2_tp3_db -p 5432:5432 -d postgres:15
    ```
2. Acesse o diretorio da aplicação e rode o springboot:
    ```
    cd ./Joao_Ramos_DR3_TP3
    mvn spring-boot:run
    ```