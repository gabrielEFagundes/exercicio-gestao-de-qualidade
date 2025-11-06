package org.example.repository;

import org.example.model.Equipamento;
import org.example.util.Conexao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EquipamentoRepositoryImpl implements EquipamentoRepository{
    @Override
    public Equipamento criarEquipamento(Equipamento equipamento) throws SQLException {
        String query = "INSERT INTO Equipamento (nome, numeroDeSerie, areaSetor, statusOperacional) VALUES (?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            var stmt = conn.prepareStatement(query)){

            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getNumeroDeSerie());
            stmt.setString(3, equipamento.getAreaSetor());
            stmt.setString(4, String.valueOf(equipamento.getStatusOperacional()));
            stmt.executeUpdate();
        }

        return equipamento;
    }

    @Override
    public Equipamento buscarEquipamentoPorId(long id) throws SQLException {
        String query = "SELECT id, nome, numeroDeSerie, areaSetor, statusOperacional WHERE id = ?";

        try(Connection conn = Conexao.conectar();
            var stmt = conn.prepareStatement(query)){

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return new Equipamento(rs.getLong("id"),
                                       rs.getString("nome"),
                                       rs.getString("numeroDeSerie"),
                                       rs.getString("areaSetor"),
                                       rs.getString("statusOperacional"));
            }
        }
        return null;
    }
}
