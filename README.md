# Football Manager

Sistema desenvolvido para gerenciamento de jogadores e clubes de futebol.

## Funcionalidades

- **Jogadores:** cadastro, listagem, busca por nome, atualização e exclusão (CRUD completo).
- **Especialização por posição:** suporte a estatísticas específicas para **Goleiros** (defesas e jogos sem sofrer gols) e **Jogadores de Linha** (gols e assistências).
- **Clubes:** cadastro, listagem, edição e exclusão de clubes, com vínculo direto aos jogadores.

## Tecnologias Utilizadas

- **Java 25** 
- **Java Swing** 
- **Maven** 
- **MySQL** + **JDBC**

## Estrutura do Projeto

```text
├── database.sql
├── pom.xml
└── src/main/
    ├── java/br/com/footballmanager/
    │   ├── database/     
    │   ├── enums/        
    │   ├── model/        
    │   ├── repository/  
    │   ├── ui/           
    │   └── Main.java     
    └── resources/
        └── db.properties 

```
## Diagrama de Classes

![Diagrama de Classes UML](diagrama.png)