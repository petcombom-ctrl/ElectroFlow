CREATE DATABASE IF NOT EXISTS electroflow CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE electroflow;

CREATE TABLE IF NOT EXISTS usuarios (
 id_usuario INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(120) NOT NULL,
 email VARCHAR(150) NOT NULL UNIQUE, senha VARCHAR(255) NOT NULL,
 cargo ENUM('Administrador','Vendedor','Estoquista') NOT NULL DEFAULT 'Vendedor',
 status_conta ENUM('Ativo','Inativo') NOT NULL DEFAULT 'Ativo'
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS clientes (
 id_cliente INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(120) NOT NULL,
 telefone VARCHAR(30), email VARCHAR(150)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS fornecedores (
 id_fornecedor INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(120) NOT NULL,
 telefone VARCHAR(30), email VARCHAR(150)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS produtos (
 id_produto INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(150) NOT NULL,
 marca VARCHAR(80) NOT NULL, categoria VARCHAR(80), preco_venda DECIMAL(10,2) NOT NULL,
 estoque_minimo INT NOT NULL DEFAULT 2, estoque_atual INT NOT NULL DEFAULT 0,
 id_fornecedor INT NULL, ativo BOOLEAN NOT NULL DEFAULT TRUE,
 CONSTRAINT fk_produto_fornecedor FOREIGN KEY (id_fornecedor) REFERENCES fornecedores(id_fornecedor) ON DELETE SET NULL,
 CONSTRAINT chk_preco CHECK (preco_venda >= 0), CONSTRAINT chk_estoque CHECK (estoque_atual >= 0)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS vendas (
 id_venda INT AUTO_INCREMENT PRIMARY KEY, id_vendedor INT NOT NULL, id_cliente INT NULL,
 data_venda TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, valor_total DECIMAL(10,2) NOT NULL DEFAULT 0.00,
 status_venda VARCHAR(30) NOT NULL DEFAULT 'Concluída', metodo_pagamento VARCHAR(40) NOT NULL,
 CONSTRAINT fk_venda_usuario FOREIGN KEY (id_vendedor) REFERENCES usuarios(id_usuario),
 CONSTRAINT fk_venda_cliente FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS itens_venda (
 id_item INT AUTO_INCREMENT PRIMARY KEY, id_venda INT NOT NULL, id_produto INT NOT NULL,
 quantidade INT NOT NULL DEFAULT 1, valor_unitario_pago DECIMAL(10,2) NOT NULL,
 CONSTRAINT fk_item_venda FOREIGN KEY (id_venda) REFERENCES vendas(id_venda),
 CONSTRAINT fk_item_produto FOREIGN KEY (id_produto) REFERENCES produtos(id_produto),
 CONSTRAINT chk_item_qtd CHECK (quantidade > 0)
) ENGINE=InnoDB;

-- Conta acadêmica inicial: admin@electroflow.local / Admin@123
INSERT INTO usuarios(nome,email,senha,cargo,status_conta)
SELECT 'Administrador ElectroFlow','admin@electroflow.local','pbkdf2$210000$mZbS7lDvRzDs/gP8D0hB7w==$3LBxWfL7EYARdFMfECIK16HaJxcFRZFoTs7MZkXkNms=','Administrador','Ativo'
WHERE NOT EXISTS (SELECT 1 FROM usuarios WHERE email='admin@electroflow.local');
INSERT INTO fornecedores(nome,telefone,email)
SELECT 'Tech Distribuidora','(21) 3333-1000','contato@techdistribuidora.local'
WHERE NOT EXISTS (SELECT 1 FROM fornecedores WHERE email='contato@techdistribuidora.local');
INSERT INTO clientes(nome,telefone,email)
SELECT 'Cliente Demonstração','(21) 99999-0000','cliente@electroflow.local'
WHERE NOT EXISTS (SELECT 1 FROM clientes WHERE email='cliente@electroflow.local');
INSERT INTO produtos(nome,marca,categoria,preco_venda,estoque_minimo,estoque_atual,id_fornecedor)
SELECT 'Smartphone X 128 GB','Electro','Celulares',1499.90,2,10,(SELECT id_fornecedor FROM fornecedores WHERE email='contato@techdistribuidora.local' LIMIT 1)
WHERE NOT EXISTS (SELECT 1 FROM produtos WHERE nome='Smartphone X 128 GB');
INSERT INTO produtos(nome,marca,categoria,preco_venda,estoque_minimo,estoque_atual,id_fornecedor)
SELECT 'Notebook Pro 15','Electro','Informática',3299.00,1,5,(SELECT id_fornecedor FROM fornecedores WHERE email='contato@techdistribuidora.local' LIMIT 1)
WHERE NOT EXISTS (SELECT 1 FROM produtos WHERE nome='Notebook Pro 15');
INSERT INTO produtos(nome,marca,categoria,preco_venda,estoque_minimo,estoque_atual,id_fornecedor)
SELECT 'Fone Bluetooth','SoundMax','Acessórios',189.90,3,20,(SELECT id_fornecedor FROM fornecedores WHERE email='contato@techdistribuidora.local' LIMIT 1)
WHERE NOT EXISTS (SELECT 1 FROM produtos WHERE nome='Fone Bluetooth');
