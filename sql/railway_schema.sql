-- LocarFilmes - estrutura e dados iniciais para o schema railway
-- IMPORTANTE: selecione o banco `railway` antes de executar este arquivo.
-- Este script recria as tabelas (DROP TABLE) e importa os dados de exemplo.
-- Faça backup antes de executar se o banco já possuir informações importantes.

-- --------------------------------------------------------
-- Servidor:                     127.0.0.1
-- Versão do servidor:           10.4.32-MariaDB - mariadb.org binary distribution
-- OS do Servidor:               Win64
-- HeidiSQL Versão:              12.20.0.7320
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Copiando estrutura do banco de dados para locarfilmes



-- Copiando estrutura para tabela railway.aluguel
DROP TABLE IF EXISTS `aluguel`;
CREATE TABLE IF NOT EXISTS `aluguel` (
  `idaluguel` int(11) NOT NULL AUTO_INCREMENT,
  `data_aluguel` date DEFAULT NULL,
  `data_devolucao_prev` date DEFAULT NULL,
  `cliente_id` int(11) DEFAULT NULL,
  `funcionario_id` int(11) DEFAULT NULL,
  `forma_pagamento_id` int(11) DEFAULT NULL,
  `valor_total` float DEFAULT NULL,
  PRIMARY KEY (`idaluguel`),
  KEY `cliente_id` (`cliente_id`),
  KEY `funcionario_id` (`funcionario_id`),
  KEY `forma_pagamento_id` (`forma_pagamento_id`),
  CONSTRAINT `aluguel_ibfk_1` FOREIGN KEY (`cliente_id`) REFERENCES `cliente` (`id_cliente`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `aluguel_ibfk_2` FOREIGN KEY (`funcionario_id`) REFERENCES `funcionario` (`idfuncionario`) ON UPDATE CASCADE,
  CONSTRAINT `aluguel_ibfk_3` FOREIGN KEY (`forma_pagamento_id`) REFERENCES `formadepagamento` (`cod_formapagamento`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.aluguel: ~1 rows (aproximadamente)
INSERT INTO `aluguel` (`idaluguel`, `data_aluguel`, `data_devolucao_prev`, `cliente_id`, `funcionario_id`, `forma_pagamento_id`, `valor_total`) VALUES
	(17, '2025-02-20', '2025-02-23', 5, 3, 5, 122);

-- Copiando estrutura para tabela railway.catalogo
DROP TABLE IF EXISTS `catalogo`;
CREATE TABLE IF NOT EXISTS `catalogo` (
  `id_catalogo` int(11) NOT NULL AUTO_INCREMENT,
  `nome_catalogo` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id_catalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.catalogo: ~2 rows (aproximadamente)
INSERT INTO `catalogo` (`id_catalogo`, `nome_catalogo`) VALUES
	(1, 'zzzz'),
	(3, 'Batman');

-- Copiando estrutura para tabela railway.class
DROP TABLE IF EXISTS `class`;
CREATE TABLE IF NOT EXISTS `class` (
  `cod_class` int(11) NOT NULL AUTO_INCREMENT,
  `classificacao` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`cod_class`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.class: ~2 rows (aproximadamente)
INSERT INTO `class` (`cod_class`, `classificacao`) VALUES
	(1, 'zzzz'),
	(3, 'ADULTO');

-- Copiando estrutura para tabela railway.cliente
DROP TABLE IF EXISTS `cliente`;
CREATE TABLE IF NOT EXISTS `cliente` (
  `id_cliente` int(11) NOT NULL AUTO_INCREMENT,
  `nome` varchar(50) DEFAULT NULL,
  `cpf` varchar(14) DEFAULT NULL,
  `telefone` varchar(20) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `endereco` varchar(100) DEFAULT NULL,
  `DATA_NASCIMENTO` date DEFAULT NULL,
  PRIMARY KEY (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.cliente: ~3 rows (aproximadamente)
INSERT INTO `cliente` (`id_cliente`, `nome`, `cpf`, `telefone`, `email`, `endereco`, `DATA_NASCIMENTO`) VALUES
	(5, 'ppp', '56665', '8585828', 'silas.aa@gmail.com', 'dfdsfsdf', '2026-07-02'),
	(10, 'Carlos', '119.098.432-98', '+55 35 12345-0987', 'suplex156@gmail.com', 'Fagonil ,150', '2000-06-05'),
	(11, 'Maria', '119.098.432-98', '+55 35 12345-0987', 'maria@gmail.com', 'Rua carneiro,150', '2004-02-19');

-- Copiando estrutura para tabela railway.filmes
DROP TABLE IF EXISTS `filmes`;
CREATE TABLE IF NOT EXISTS `filmes` (
  `idfilmes` int(11) NOT NULL AUTO_INCREMENT,
  `titulo` varchar(50) DEFAULT NULL,
  `anoLancamento` year(4) DEFAULT NULL,
  `precoAluguel` float DEFAULT NULL,
  `duracao` int(11) DEFAULT NULL,
  `catalogo_id` int(11) DEFAULT NULL,
  `genero_id` int(11) DEFAULT NULL,
  `classificacao_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`idfilmes`),
  KEY `catalogo_id` (`catalogo_id`),
  KEY `genero_id` (`genero_id`),
  KEY `classificacao_id` (`classificacao_id`),
  CONSTRAINT `filmes_ibfk_1` FOREIGN KEY (`catalogo_id`) REFERENCES `catalogo` (`id_catalogo`) ON UPDATE CASCADE,
  CONSTRAINT `filmes_ibfk_2` FOREIGN KEY (`genero_id`) REFERENCES `genero_filme` (`idgenero_filme`) ON UPDATE CASCADE,
  CONSTRAINT `filmes_ibfk_3` FOREIGN KEY (`classificacao_id`) REFERENCES `class` (`cod_class`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.filmes: ~2 rows (aproximadamente)
INSERT INTO `filmes` (`idfilmes`, `titulo`, `anoLancamento`, `precoAluguel`, `duracao`, `catalogo_id`, `genero_id`, `classificacao_id`) VALUES
	(7, 'O Batman', '2028', 122, 120, 3, 3, 3),
	(8, 'O Batman 2', '2029', 188, 190, 3, 3, 3);

-- Copiando estrutura para tabela railway.filmesporaluguel
DROP TABLE IF EXISTS `filmesporaluguel`;
CREATE TABLE IF NOT EXISTS `filmesporaluguel` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `filme_id` int(11) DEFAULT NULL,
  `aluguel_id` int(11) DEFAULT NULL,
  `quantidade` int(11) DEFAULT 1,
  PRIMARY KEY (`id`),
  KEY `filme_id` (`filme_id`),
  KEY `aluguel_id` (`aluguel_id`),
  CONSTRAINT `filmesporaluguel_ibfk_1` FOREIGN KEY (`filme_id`) REFERENCES `filmes` (`idfilmes`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `filmesporaluguel_ibfk_2` FOREIGN KEY (`aluguel_id`) REFERENCES `aluguel` (`idaluguel`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.filmesporaluguel: ~1 rows (aproximadamente)
INSERT INTO `filmesporaluguel` (`id`, `filme_id`, `aluguel_id`, `quantidade`) VALUES
	(21, 7, 17, 1);

-- Copiando estrutura para tabela railway.formadepagamento
DROP TABLE IF EXISTS `formadepagamento`;
CREATE TABLE IF NOT EXISTS `formadepagamento` (
  `cod_formapagamento` int(11) NOT NULL AUTO_INCREMENT,
  `tipo_pagamento` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`cod_formapagamento`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.formadepagamento: ~3 rows (aproximadamente)
INSERT INTO `formadepagamento` (`cod_formapagamento`, `tipo_pagamento`) VALUES
	(4, 'DINHEIRO'),
	(5, 'CARTÃO'),
	(6, 'PIX');

-- Copiando estrutura para tabela railway.funcionario
DROP TABLE IF EXISTS `funcionario`;
CREATE TABLE IF NOT EXISTS `funcionario` (
  `idfuncionario` int(11) NOT NULL AUTO_INCREMENT,
  `nome` varchar(50) DEFAULT NULL,
  `cargo` varchar(50) DEFAULT NULL,
  `dataNascimento` date DEFAULT NULL,
  `cpf` varchar(50) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `endereco` varchar(50) DEFAULT NULL,
  `carteiraTrabalho` varchar(50) DEFAULT NULL,
  `telefone` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idfuncionario`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.funcionario: ~1 rows (aproximadamente)
INSERT INTO `funcionario` (`idfuncionario`, `nome`, `cargo`, `dataNascimento`, `cpf`, `email`, `endereco`, `carteiraTrabalho`, `telefone`) VALUES
	(3, 'jose', 'Administrador', '2026-07-17', '119.098.432-98', 'suplex156@gmail.com', 'Rua sergay ,150', '12345', '+55 35 12345-0987');

-- Copiando estrutura para tabela railway.genero_filme
DROP TABLE IF EXISTS `genero_filme`;
CREATE TABLE IF NOT EXISTS `genero_filme` (
  `idgenero_filme` int(11) NOT NULL AUTO_INCREMENT,
  `nome_genero` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idgenero_filme`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.genero_filme: ~1 rows (aproximadamente)
INSERT INTO `genero_filme` (`idgenero_filme`, `nome_genero`) VALUES
	(3, 'Investigativo');

-- Copiando estrutura para tabela railway.multa
DROP TABLE IF EXISTS `multa`;
CREATE TABLE IF NOT EXISTS `multa` (
  `idmulta` int(11) NOT NULL AUTO_INCREMENT,
  `valor_multa` float DEFAULT NULL,
  `motivo` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idmulta`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Copiando dados para a tabela railway.multa: ~1 rows (aproximadamente)
INSERT INTO `multa` (`idmulta`, `valor_multa`, `motivo`) VALUES
	(4, 9786.15, 'sim');

-- Copiando estrutura para tabela railway.token_recuperacao
DROP TABLE IF EXISTS `token_recuperacao`;
CREATE TABLE IF NOT EXISTS `token_recuperacao` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `usuario_id` int(11) NOT NULL,
  `token_hash` char(64) NOT NULL,
  `expira_em` datetime NOT NULL,
  `usado` tinyint(1) NOT NULL DEFAULT 0,
  `criado_em` datetime NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  UNIQUE KEY `token_hash` (`token_hash`),
  KEY `fk_token_usuario` (`usuario_id`),
  CONSTRAINT `fk_token_usuario` FOREIGN KEY (`usuario_id`) REFERENCES `usuario` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Copiando dados para a tabela railway.token_recuperacao: ~1 rows (aproximadamente)
INSERT INTO `token_recuperacao` (`id`, `usuario_id`, `token_hash`, `expira_em`, `usado`, `criado_em`) VALUES
	(1, 1, 'de3c780f65b3d059fb7ee5fe955e80900621fd194b9cc04ca848324110efb054', '2026-10-27 21:56:02', 0, '2026-10-27 21:26:02');

-- Copiando estrutura para tabela railway.usuario
DROP TABLE IF EXISTS `usuario`;
CREATE TABLE IF NOT EXISTS `usuario` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nomeusuario` varchar(255) NOT NULL,
  `senhahash` varchar(60) NOT NULL,
  `email` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nomeusuario` (`nomeusuario`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Copiando dados para a tabela railway.usuario: ~1 rows (aproximadamente)
INSERT INTO `usuario` (`id`, `nomeusuario`, `senhahash`, `email`) VALUES
	(1, 'ph157', '$2a$12$c0QCCZr59nOxVK9UmYWqrezI0KoiCDFs.hcPA.YsuxaQmDSrSZrdC', 'pedro.caixeta@alunos.ifsuldeminas.edu.br');

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
