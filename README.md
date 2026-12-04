# Football Manager (Amazon Corretto 25 + MySQL + Swing)

Sistema acadêmico simples para gerenciar jogadores e clubes de futebol.

## Como executar

1. **Banco de Dados:**
   - Abra o MySQL Workbench e execute o arquivo `database.sql` para criar o banco `football_manager` e as tabelas `clube` e `jogador`.

2. **Senha do MySQL:**
   - Abra `src/main/resources/db.properties` e coloque a senha do seu MySQL em `db.password=`.

3. **Abrir e rodar no IntelliJ:**
   - Extraia este ZIP em uma pasta nova.
   - No IntelliJ IDEA, vá em **File > Open** e selecione a pasta extraída (onde está o `pom.xml`).
   - Aguarde o Maven baixar a dependência do MySQL e execute `Main.java`.
