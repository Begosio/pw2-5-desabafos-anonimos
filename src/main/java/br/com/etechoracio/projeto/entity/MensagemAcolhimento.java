package br.com.etechoracio.projeto.entity;

import br.com.etechoracio.projeto.enums.GrauUrgenciaEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "MensagemAcolhimento")
public class MensagemAcolhimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mensagem")
    private Long id;
    @Column(name = "conteudo")
    private String conteudo;
    @Column(name = "assunto")
    private String assunto;
    @Column(name = "turma_origem")
    private String turmaOrigem;
    @Column(name = "grau_urgencia")
    @Enumerated(EnumType.STRING)
    private GrauUrgenciaEnum grauUrgencia;
    @Column(name = "respondida")
    private boolean respondida;
    @Column(name = "data_envio")
    private LocalDateTime dataEnvio;
}
