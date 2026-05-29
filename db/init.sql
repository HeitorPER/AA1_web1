CREATE DATABASE IF NOT EXISTS prova1
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE prova1;

CREATE TABLE IF NOT EXISTS funcao (
  id INT PRIMARY KEY AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS departamento (
  id INT PRIMARY KEY AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS colaborador (
  id INT PRIMARY KEY AUTO_INCREMENT,
  nome VARCHAR(150) NOT NULL,
  idade INT NOT NULL,
  funcao_id INT NOT NULL,
  CONSTRAINT fk_colaborador_funcao
    FOREIGN KEY (funcao_id) REFERENCES funcao(id)
);

CREATE TABLE IF NOT EXISTS colaborador_departamento (
  colaborador_id INT NOT NULL,
  departamento_id INT NOT NULL,
  PRIMARY KEY (colaborador_id, departamento_id),
  CONSTRAINT fk_colaborador_departamento_colaborador
    FOREIGN KEY (colaborador_id) REFERENCES colaborador(id)
    ON DELETE CASCADE,
  CONSTRAINT fk_colaborador_departamento_departamento
    FOREIGN KEY (departamento_id) REFERENCES departamento(id)
);

INSERT INTO funcao (nome) VALUES
  ('Programador'),
  ('Tech Lead'),
  ('Engenheiro de Software'),
  ('QA'),
  ('Product Owner')
ON DUPLICATE KEY UPDATE nome = VALUES(nome);

INSERT INTO departamento (nome) VALUES
  ('Produto A'),
  ('Produto B'),
  ('Sistemas Internos'),
  ('Clientes Internacionais')
ON DUPLICATE KEY UPDATE nome = VALUES(nome);

INSERT INTO colaborador (id, nome, idade, funcao_id) VALUES
  (1, 'Ana Souza', 28, 1),
  (2, 'Bruno Lima', 35, 2)
ON DUPLICATE KEY UPDATE
  nome = VALUES(nome),
  idade = VALUES(idade),
  funcao_id = VALUES(funcao_id);

INSERT INTO colaborador_departamento (colaborador_id, departamento_id) VALUES
  (1, 1),
  (1, 3),
  (2, 2),
  (2, 4)
ON DUPLICATE KEY UPDATE
  colaborador_id = VALUES(colaborador_id),
  departamento_id = VALUES(departamento_id);
