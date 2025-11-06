package org.example.repository;

import org.example.model.AcaoCorretiva;
import org.example.util.Conexao;

import java.sql.Connection;
import java.sql.SQLException;

public class AcaoCorretivaRepositoryImpl implements AcaoCorretivaRepository{

    @Override
    public AcaoCorretiva registrarConclusaoDeAcao(AcaoCorretiva acao) throws SQLException {
        String insertQuery = "INSERT INTO AcaoCorretiva (falhaId, dataHoraInicio, dataHoraFim, responsavel, descricaoAcao) VALUES (?,?,?,?,?)";
        String updateFalhaQuery = "UPDATE Falha SET status = 'RESOLVIDA' WHERE id = ?";
        String updateEquipamentoQuery = "UPDATE Equipamento SET statusOperacional = 'OPERACIONAL' WHERE id = ?";

        try(Connection conn = Conexao.conectar();
            // insert na acaoCorretiva
            var stmtInsert = conn.prepareStatement(insertQuery)){

            stmtInsert.setLong(1, acao.getFalhaId());
            stmtInsert.setDate(2, acao.getDataHoraInicio());
            stmtInsert.setDate(3, acao.getDataHoraFim());
            stmtInsert.setString(4, acao.getResponsavel());
            stmtInsert.setString(5, acao.getDescricaoAcao());
            stmtInsert.executeUpdate();

            // update na falha
            var stmtUpdateFalha = conn.prepareStatement(updateFalhaQuery);

            stmtUpdateFalha.setLong(1, acao.getFalhaId());
            stmtUpdateFalha.executeUpdate();

            // update no equipamento se critica TODO
        }

        return acao;
    }
}
