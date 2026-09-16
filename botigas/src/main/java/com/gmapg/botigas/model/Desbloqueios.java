package com.gmapg.botigas.model;

import java.time.LocalDate;

import org.hibernate.annotations.Immutable;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Immutable
@Table(name = "gmapg_desbloqueios")
public class Desbloqueios {
    
    @Id
    @Column(name = "dbq_id_desbloqueio")
    private String idDesbloqueio;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ctt_processo_instrutivo")
    private Contratos processoInstrutivo;

    @Column(name = "dbq_data_entrada", nullable = false)
    private LocalDate dataEntrada;

    @Column(name = "dbq_processo_rio")
    private String processoRio;

    @Column(name = "dbq_numero_oficio")
    private String numeroOficio;

    @Column(name = "dbq_competencia")
    private String competencia;

    @Column(name = "dbq_acoes_modulos")
    private String acoesModulos;

    @Column(name = "dbq_data_pedido_autorizacao")
    private LocalDate pedidoAutorizacao;

    @Column(name = "dbq_data_autorizacao")
    private LocalDate autorizacao;

    @Column(name = "dbq_data_envio_formulario")
    private LocalDate envioFormulario;

    @Column(name = "dbq_data_retorno_formulario")
    private LocalDate retornoFormulario;

    @Column(name = "dbq_data_encaminhamento_ciencia")
    private LocalDate encaminhamentoCiencia;

    @Column(name = "dbq_data_ciencia")
    private LocalDate ciencia;

    @Column(name = "dbq_andamento")
    private String andamento;

    @Column(name = "dbq_status")
    private String status;

    @Column(name = "dbq_tipo_justificativa")
    private String tipoJustificativa;

    public String getIdDesbloqueio() {
        return idDesbloqueio;
    }

    public Contratos getProcessoInstrutivo() {
        return processoInstrutivo;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public String getProcessoRio() {
        return processoRio;
    }

    public String getNumeroOficio() {
        return numeroOficio;
    }

    public String getCompetencia() {
        return competencia;
    }

    public String getAcoesModulos() {
        return acoesModulos;
    }

    public LocalDate getPedidoAutorizacao() {
        return pedidoAutorizacao;
    }

    public LocalDate getAutorizacao() {
        return autorizacao;
    }

    public LocalDate getEnvioFormulario() {
        return envioFormulario;
    }

    public LocalDate getRetornoFormulario() {
        return retornoFormulario;
    }

    public LocalDate getEncaminhamentoCiencia() {
        return encaminhamentoCiencia;
    }

    public LocalDate getCiencia() {
        return ciencia;
    }

    public String getAndamento() {
        return andamento;
    }

    public String getStatus() {
        return status;
    }

    public String getTipoJustificativa() {
        return tipoJustificativa;
    }

}
