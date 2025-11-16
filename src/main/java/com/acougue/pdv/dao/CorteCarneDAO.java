package com.acougue.pdv.dao;

import com.acougue.pdv.model.CorteCarne;
import com.acougue.pdv.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CorteCarneDAO {
    public void salvar(CorteCarne corte) {
        String sql = "INSERT INTO corte_carne (nome, peso, custo_kg, margem, preco_final, reaproveitado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, corte.getNome());
            stmt.setDouble(2, corte.getPeso());
            stmt.setDouble(3, corte.getCustoKg());
            stmt.setDouble(4, corte.getMargem());
            stmt.setDouble(5, corte.getPrecoFinal());
            stmt.setBoolean(6, corte.isReaproveitado());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
