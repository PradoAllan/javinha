package com.gmapg.botigas.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.hibernate.annotations.Immutable;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;


@Entity
@Immutable 
@Table(name = "nc_contratos")
public class Contratos {

    @Id
    @Column(name = "ctt_processo_instrutivo")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "itt_instituicao_parceira", nullable = false)
    private Instituicao instituicaoParceira;

    @Column(name = "cms_codigo_processorio")
    private Integer codigoProcessoRio;

    @Column(name = "ctt_processo_rio")
    private String processoRio;

    @Column(name = "ctt_tipo_instrumento", nullable = false)
    private String tipoInstrumento;

    @Column(name = "ctt_numero_instrumento", nullable = false)
    private String numeroInstrumento;

    @Column(name = "ctt_unidades_instrumento", nullable = false)
    private String unidadesInstrumento;

    @Column(name = "ctt_subsecretaria", nullable = false)
    private String subsecretaria;

    @Column(name = "ctt_objeto", nullable = false)
    private String objeto;

    @Column(name = "ctt_data_assinatura")
    private LocalDate dataAssinatura;

    @Column(name = "ctt_inicio_vigencia")
    private LocalDate inicioVigencia;

    @Column(name = "ctt_fim_vigencia")
    private LocalDate fimVigencia;

    @Column(name = "ctt_data_interrupcao")
    private LocalDate dataInterrupcao;

    @Column(name = "ctt_data_termino")
    private LocalDate dataTermino;

    @Column(name = "ctt_valor_contratual")
    private BigDecimal valorContratual;

    @Column(name = "ctt_processo_repasse")
    private String processoRepasse;

    @Column(name = "ctt_uo")
    private String uo;

    @Column(name = "ctt_prioridade")
    private String prioridade;

    @Column(name = "ctt_numero_painel")
    private String numeroPainel;

    @Column(name = "ctt_numero_ergon")
    private String numeroErgon;

    @Column(name = "ctt_vigente")
    private Boolean vigente;

    public String getId() {
        return id;
    }

    public Instituicao getInstituicaoParceira() {
        return instituicaoParceira;
    }

    public Integer getCodigoProcessoRio() {
        return codigoProcessoRio;
    }

    public String getProcessoRio() {
        return processoRio;
    }

    public String getTipoInstrumento() {
        return tipoInstrumento;
    }

    public String getNumeroInstrumento() {
        return numeroInstrumento;
    }

    public String getUnidadesInstrumento() {
        return unidadesInstrumento;
    }

    public String getSubsecretaria() {
        return subsecretaria;
    }

    public String getObjeto() {
        return objeto;
    }

    public LocalDate getDataAssinatura() {
        return dataAssinatura;
    }

    public LocalDate getInicioVigencia() {
        return inicioVigencia;
    }

    public LocalDate getFimVigencia() {
        return fimVigencia;
    }

    public LocalDate getDataInterrupcao() {
        return dataInterrupcao;
    }

    public LocalDate getDataTermino() {
        return dataTermino;
    }

    public BigDecimal getValorContratual() {
        return valorContratual;
    }

    public String getProcessoRepasse() {
        return processoRepasse;
    }

    public String getUo() {
        return uo;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public String getNumeroPainel() {
        return numeroPainel;
    }

    public String getNumeroErgon() {
        return numeroErgon;
    }

    public Boolean getVigente() {
        return vigente;
    }

}
