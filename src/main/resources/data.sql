-- Script SQL para criação das tabelas de usuários

-- Criar tabela usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    login VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    nivel_usuario VARCHAR(50),
    data_ultima_alteracao DATE,
    rua VARCHAR(255),
    numero VARCHAR(20),
    cidade VARCHAR(100),
    cep VARCHAR(10),
    created_at DATE DEFAULT CURRENT_TIMESTAMP,
    updated_at DATE DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Criar índices para melhorar performance
CREATE INDEX idx_email ON usuarios(email);
CREATE INDEX idx_login ON usuarios(login);
CREATE INDEX idx_nome ON usuarios(nome);

-- Exemplo: Insertar um usuário de teste
-- INSERT INTO usuarios (nome, email, login, senha, nivel_usuario, data_ultima_alteracao, rua, numero, cidade, cep)
-- VALUES ('Usuário Teste', 'teste@example.com', 'teste123', '$2a$10$...(senha criptografada)', 'USER', NOW(), 'Rua Teste', '123', 'São Paulo', '01000-000');

