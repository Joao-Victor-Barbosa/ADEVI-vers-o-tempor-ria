package com.adevi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "vagas")
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 180)
    private String titulo;

    @Column(nullable = false, length = 160)
    private String empresa;

    @Column(length = 4000)
    private String descricao;

    @Column(length = 2000)
    private String requisitos;

    @Column(length = 160)
    private String localidade;

    @Column(length = 500)
    private String linkCandidatura;

    private LocalDate dataAbertura;

    private LocalDate dataEncerramento;

    @Column(nullable = false)
    private boolean seloEsgVerificado;

    @Column(length = 40)
    private String tipoCertificacao;

    @Column(length = 500)
    private String linkComprovante;

    @Column(nullable = false)
    private boolean ativa = true;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "criador_id", nullable = false)
    private Usuario criador;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(String requisitos) {
        this.requisitos = requisitos;
    }

    public String getLocalidade() {
        return localidade;
    }

    public void setLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public String getLinkCandidatura() {
        return linkCandidatura;
    }

    public void setLinkCandidatura(String linkCandidatura) {
        this.linkCandidatura = linkCandidatura;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataEncerramento() {
        return dataEncerramento;
    }

    public void setDataEncerramento(LocalDate dataEncerramento) {
        this.dataEncerramento = dataEncerramento;
    }

    public boolean isSeloEsgVerificado() {
        return seloEsgVerificado;
    }

    public void setSeloEsgVerificado(boolean seloEsgVerificado) {
        this.seloEsgVerificado = seloEsgVerificado;
    }

    public String getTipoCertificacao() {
        return tipoCertificacao;
    }

    public void setTipoCertificacao(String tipoCertificacao) {
        this.tipoCertificacao = tipoCertificacao;
    }

    public String getLinkComprovante() {
        return linkComprovante;
    }

    public void setLinkComprovante(String linkComprovante) {
        this.linkComprovante = linkComprovante;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public Usuario getCriador() {
        return criador;
    }

    public void setCriador(Usuario criador) {
        this.criador = criador;
    }
}
