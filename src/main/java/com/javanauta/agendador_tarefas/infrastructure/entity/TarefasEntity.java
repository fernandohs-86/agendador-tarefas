package com.javanauta.agendador_tarefas.infrastructure.entity;

import com.javanauta.agendador_tarefas.infrastructure.enums.EstatusNotificacaoEnum;
import jdk.jfr.SettingDefinition;
import jdk.jshell.Snippet;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document("tarefa")
public class TarefasEntity {

    @Id
    private String id;
    private String nomeTarefa;
    private String descricao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataEvento;
    private String emailUsuario;
    private LocalDateTime dataAlteracao;
    private EstatusNotificacaoEnum estatusNotificacaoEnum;

}
