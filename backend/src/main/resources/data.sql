-- ROLES
INSERT INTO TB_ROLE (ID, AUTHORITY) VALUES (1, 'ROLE_ADMIN');
INSERT INTO TB_ROLE (ID, AUTHORITY) VALUES (2, 'ROLE_USER');


-- Usuários
INSERT INTO TB_USUARIO (ATIVO, SALDO, SALDO_DEVEDOR, DATA_CRIACAO, CPF, LOGIN, NOME_COMPLETO, SENHA)
VALUES (TRUE, 1000.00, 0.00, CURRENT_TIMESTAMP, '59575627008', 'admin', 'Administrador do Sistema', '$2a$10$kQzjkbwSh6t8wAslZV23meIXW1N8GcjuJBXZ2BdYOf9ClkzGLDsBa');

INSERT INTO TB_USUARIO (ATIVO, SALDO, SALDO_DEVEDOR, DATA_CRIACAO, CPF, LOGIN, NOME_COMPLETO, SENHA)
VALUES (TRUE, 500.00, 0.00, CURRENT_TIMESTAMP, '54080941030', 'joao', 'João Silva', '$2a$10$kQzjkbwSh6t8wAslZV23meIXW1N8GcjuJBXZ2BdYOf9ClkzGLDsBa');

INSERT INTO TB_USUARIO (ATIVO, SALDO, SALDO_DEVEDOR, DATA_CRIACAO, CPF, LOGIN, NOME_COMPLETO, SENHA)
VALUES (TRUE, 250.00, 50.00, CURRENT_TIMESTAMP, '53668467064', 'maria', 'Maria Souza', '$2a$10$kQzjkbwSh6t8wAslZV23meIXW1N8GcjuJBXZ2BdYOf9ClkzGLDsBa');

-- User ↔ Role

-- admin como ADMIN
INSERT INTO TB_USER_ROLE (ROLE_ID, USER_ID) VALUES (1, 1);

-- joao e maria como USER
INSERT INTO TB_USER_ROLE (ROLE_ID, USER_ID) VALUES (2, 2);
INSERT INTO TB_USER_ROLE (ROLE_ID, USER_ID) VALUES (2, 3);

-- Transação
INSERT INTO TB_TRANSACAO (tipo_transacao, valor, juros, saldo_anterior, saldo_atual, descricao, data_hora, usuario_id)
VALUES ('DEPOSITO', 500.00, 0.00, 500.00, 1000.00, 'Depósito inicial', CURRENT_TIMESTAMP, 1);

INSERT INTO TB_TRANSACAO ( tipo_transacao, valor, juros, saldo_anterior, saldo_atual, descricao, data_hora, usuario_id)
VALUES ('PAGAMENTO_CONTA', 100.00, 0.00, 1000.00, 900.00, 'Pagamento boleto', CURRENT_TIMESTAMP, 1);

INSERT INTO TB_TRANSACAO ( tipo_transacao, valor, juros, saldo_anterior, saldo_atual, descricao, data_hora, usuario_id)
VALUES ('DEPOSITO', 300.00, 0.00, 200.00, 500.00, 'Depósito conta João', CURRENT_TIMESTAMP, 2);

INSERT INTO TB_TRANSACAO ( tipo_transacao, valor, juros, saldo_anterior, saldo_atual, descricao, data_hora, usuario_id)
VALUES ('PAGAMENTO_CONTA', 50.00, 5.00, 300.00, 250.00, 'Compra parcelada', CURRENT_TIMESTAMP, 3);
