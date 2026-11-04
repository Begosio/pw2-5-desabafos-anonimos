create database projeto;

use projeto;

create Table MensagemAcolhimento(
    id_mensagem BIGINT PRIMARY KEY IDENTITY ,
    conteudo varchar(200),
    assunto VARCHAR(100),
    turma_origem varchar(50),
    grau_urgencia VARCHAR(50),
    respondida BOOLEAN,
    data_envio DATETIME2(6)
);