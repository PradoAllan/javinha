package com.gmapg.botigas.model;

import org.hibernate.annotations.Immutable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Immutable
@Table(name = "nc_instituicoes")
public class Instituicao {

    @Id
    @Column(name = "itt_instituicao_parceira")
    private String id;

    @Column(name = "itt_cnpj")
    private String cnpj;

    @Column(name = "itt_emails")
    private String emails;

    @Column(name = "itt_nome_painel")
    private String nomePainel;

    @Column(name = "itt_nome_ergon")
    private String nomeErgon;

    @Column(name = "itt_codigo_painel")
    private String codigoPainel;

    public String getId() {
        return id;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getEmails() {
        return emails;
    }

    public String getNomePainel() {
        return nomePainel;
    }

    public String getNomeErgon() {
        return nomeErgon;
    }

    public String getCodigoPainel() {
        return codigoPainel;
    }
}
