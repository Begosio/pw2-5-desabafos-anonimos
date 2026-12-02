create database projeto;

use projeto;

create Table MensagemAcolhimento(
    id_mensagem BIGINT PRIMARY KEY IDENTITY ,
    conteudo varchar(200),
    assunto VARCHAR(100),
    turma_origem varchar(50),
    grau_urgencia VARCHAR(50),
    respondida bit,
    data_envio DATETIME2(6)
);

insert into MensagemAcolhimento values('Content Mensagem', 'Content Mensagem', '2B', 'ALTA', 1, GETDATE());

select * from MensagemAcolhimento;