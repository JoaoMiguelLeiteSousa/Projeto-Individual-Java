CREATE DATABASE IF NOT EXISTS football_manager;
USE football_manager;

CREATE TABLE IF NOT EXISTS clube (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cidade VARCHAR(60) NOT NULL,
    pais VARCHAR(60) NOT NULL
);

CREATE TABLE IF NOT EXISTS jogador (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INT NOT NULL,
    nacionalidade VARCHAR(60) NOT NULL,
    numero_camisa INT NOT NULL,
    posicao VARCHAR(30) NOT NULL,
    pe_dominante VARCHAR(30) NOT NULL,
    valor_mercado DOUBLE NOT NULL,
    id_clube INT NULL,
    defesas INT DEFAULT 0,
    jogos_sem_sofrer_gols INT DEFAULT 0,
    gols INT DEFAULT 0,
    assistencias INT DEFAULT 0,
    FOREIGN KEY (id_clube) REFERENCES clube(id)
);

-- Dados de exemplo para testar
INSERT INTO clube (nome, cidade, pais) VALUES
('São Paulo FC', 'São Paulo', 'Brasil'),
('Flamengo', 'Rio de Janeiro', 'Brasil'),
('Real Madrid', 'Madri', 'Espanha');

INSERT INTO jogador (nome, idade, nacionalidade, numero_camisa, posicao, pe_dominante, valor_mercado, id_clube, defesas, jogos_sem_sofrer_gols, gols, assistencias) VALUES
('Rafael', 35, 'Brasileiro', 23, 'GOLEIRO', 'DIREITO', 12000000, 1, 130, 40, 0, 0),
('Lucas Moura', 32, 'Brasileiro', 7, 'MEIA', 'DIREITO', 35000000, 1, 0, 0, 18, 12),
('Pedro', 27, 'Brasileiro', 9, 'ATACANTE', 'DIREITO', 110000000, 2, 0, 0, 30, 8);
