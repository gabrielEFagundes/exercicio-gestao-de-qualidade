package org.example.model;

import org.example.model.enums.Criticidade;
import org.example.model.enums.StatusFalha;

import java.sql.Date;

public class Falha {

    private long id;
    private long equipamentoId;
    private Date dataHoraOcorrencia;
    private String descricao;
    private Criticidade criticidade;
    private StatusFalha status;
    private double tempoParadaHoras;

    public Falha(long id, long equipamentoId, Date dataHoraOcorrencia, String descricao, Criticidade criticidade, StatusFalha status, double tempoParadaHoras) {
        this.id = id;
        this.equipamentoId = equipamentoId;
        this.dataHoraOcorrencia = dataHoraOcorrencia;
        this.descricao = descricao;
        this.criticidade = criticidade;
        this.status = status;
        this.tempoParadaHoras = tempoParadaHoras;
    }

    public Falha(long equipamentoId, Date dataHoraOcorrencia, String descricao, Criticidade criticidade, StatusFalha status, double tempoParadaHoras) {
        this.equipamentoId = equipamentoId;
        this.dataHoraOcorrencia = dataHoraOcorrencia;
        this.descricao = descricao;
        this.criticidade = criticidade;
        this.status = status;
        this.tempoParadaHoras = tempoParadaHoras;
    }

    public Falha(long id, long equipamentoId, Date dataHoraOcorrencia, String descricao, String criticidade, String status, double tempoParadaHoras) {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getEquipamentoId() {
        return equipamentoId;
    }

    public void setEquipamentoId(long equipamentoId) {
        this.equipamentoId = equipamentoId;
    }

    public Date getDataHoraOcorrencia() {
        return dataHoraOcorrencia;
    }

    public void setDataHoraOcorrencia(Date dataHoraOcorrencia) {
        this.dataHoraOcorrencia = dataHoraOcorrencia;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Criticidade getCriticidade() {
        return criticidade;
    }

    public void setCriticidade(Criticidade criticidade) {
        this.criticidade = criticidade;
    }

    public StatusFalha getStatus() {
        return status;
    }

    public void setStatus(StatusFalha status) {
        this.status = status;
    }

    public double getTempoParadaHoras() {
        return tempoParadaHoras;
    }

    public void setTempoParadaHoras(double tempoParadaHoras) {
        this.tempoParadaHoras = tempoParadaHoras;
    }
}
