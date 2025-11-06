package org.example.service;

import org.example.model.Equipamento;
import org.example.model.Falha;
import org.example.model.enums.Criticidade;
import org.example.repository.FalhaRepository;
import org.example.repository.FalhaRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class FalhaServiceImpl implements FalhaService {

    FalhaRepository repository = new FalhaRepositoryImpl();
    EquipamentoService equipamentoService = new EquipamentoServiceImpl();

    @Override
    public Falha registrarNovaFalha(Falha falha) throws SQLException {
        Equipamento equipamento = equipamentoService.buscarEquipamentoPorId(falha.getEquipamentoId());

        if(equipamento == null) {
           throw new RuntimeException();

        }else if(falha.getCriticidade().equals(String.valueOf(Criticidade.CRITICA))){
            // como atualizar a criticidade sem ter um metodo que faz isso?
        }

        return repository.registrarNovaFalha(falha);
    }

    @Override
    public List<Falha> buscarFalhasCriticasAbertas() throws SQLException {
        return repository.buscarFalhasCriticasAbertas();
    }
}
