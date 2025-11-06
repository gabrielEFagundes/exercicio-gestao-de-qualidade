package org.example.repository;

import org.example.model.Falha;
import org.example.model.enums.StatusFalha;
import org.example.util.Conexao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FalhaRepositoryImpl implements FalhaRepository {
    @Override
    public Falha registrarNovaFalha(Falha falha) throws SQLException {
        String query = "INSERT INTO Falha (equipamentoId, dataHoraOcorrencia, descricao, criticidade, status, tempoParadaHoras) VALUES (?,?,?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            var stmt = conn.prepareStatement(query)){

            stmt.setLong(1, falha.getEquipamentoId());
            stmt.setDate(2, falha.getDataHoraOcorrencia());
            stmt.setString(3, falha.getDescricao());
            stmt.setString(4, String.valueOf(falha.getCriticidade()));
            stmt.setString(5, String.valueOf(StatusFalha.ABERTA));
            stmt.setDouble(6, falha.getTempoParadaHoras());
            stmt.executeUpdate();
        }

        return falha;
    }

    @Override
    public List<Falha> buscarFalhasCriticasAbertas() throws SQLException {
        String query = """
                SELECT id, equipamentoId, dataHoraOcorrencia, descricao, criticidade, status, tempoParadaHoras
                FROM Falha
                WHERE status LIKE 'ABERTA' AND criticidade LIKE 'CRITICA'
                """;
        List<Falha> falhas = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
            var stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                falhas.add(new Falha(
                        rs.getLong("id"),
                        rs.getLong("equipamentoId"),
                        rs.getDate("dataHoraOcorrencia"),
                        rs.getString("descricao"),
                        rs.getString("criticidade"),
                        rs.getString("status"),
                        rs.getDouble("tempoParadaHoras")
                ));
            }
        }
        return falhas;
    }
}
