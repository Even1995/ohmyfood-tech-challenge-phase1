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
    cep VARCHAR(10)
);
