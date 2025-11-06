package org.example.model;

import java.sql.Date;

public class AcaoCorretiva {

    private long id;
    private long falhaId;
    private Date dataHoraInicio;
    private Date dataHoraFim;
    private String responsavel;
    private String descricaoAcao;

    public AcaoCorretiva(long id, long falhaId, Date dataHoraInicio, Date dataHoraFim, String responsavel, String descricaoAcao) {
        this.id = id;
        this.falhaId = falhaId;
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraFim = dataHoraFim;
        this.responsavel = responsavel;
        this.descricaoAcao = descricaoAcao;
    }

    public AcaoCorretiva(long falhaId, Date dataHoraInicio, Date dataHoraFim, String responsavel, String descricaoAcao) {
        this.falhaId = falhaId;
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraFim = dataHoraFim;
        this.responsavel = responsavel;
        this.descricaoAcao = descricaoAcao;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getFalhaId() {
        return falhaId;
    }

    public void setFalhaId(long falhaId) {
        this.falhaId = falhaId;
    }

    public Date getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(Date dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public Date getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(Date dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getDescricaoAcao() {
        return descricaoAcao;
    }

    public void setDescricaoAcao(String descricaoAcao) {
        this.descricaoAcao = descricaoAcao;
    }
}
