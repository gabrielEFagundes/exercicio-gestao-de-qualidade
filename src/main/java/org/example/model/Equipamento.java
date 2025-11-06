package org.example.model;

import org.example.model.enums.EquipamentoEnum;

public class Equipamento {

    private Long id;
    private String nome;
    private String numeroDeSerie;
    private String areaSetor;
    private EquipamentoEnum statusOperacional;

    public Equipamento(String nome, String numeroDeSerie, String areaSetor, EquipamentoEnum statusOperacional) {
        this.nome = nome;
        this.numeroDeSerie = numeroDeSerie;
        this.areaSetor = areaSetor;
        this.statusOperacional = statusOperacional;
    }

    public Equipamento(Long id, String nome, String numeroDeSerie, String areaSetor, EquipamentoEnum statusOperacional) {
        this.id = id;
        this.nome = nome;
        this.numeroDeSerie = numeroDeSerie;
        this.areaSetor = areaSetor;
        this.statusOperacional = statusOperacional;
    }

    public Equipamento(Long id, String nome, String numeroDeSerie, String areaSetor, String statusOperacional) {
        this.id = id;
        this.nome = nome;
        this.numeroDeSerie = numeroDeSerie;
        this.areaSetor = areaSetor;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNumeroDeSerie() {
        return numeroDeSerie;
    }

    public void setNumeroDeSerie(String numeroDeSerie) {
        this.numeroDeSerie = numeroDeSerie;
    }

    public String getAreaSetor() {
        return areaSetor;
    }

    public void setAreaSetor(String areaSetor) {
        this.areaSetor = areaSetor;
    }

    public EquipamentoEnum getStatusOperacional() {
        return statusOperacional;
    }

    public void setStatusOperacional(EquipamentoEnum statusOperacional) {
        this.statusOperacional = statusOperacional;
    }
}
