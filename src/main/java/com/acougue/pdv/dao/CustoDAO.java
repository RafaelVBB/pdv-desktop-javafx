package com.acougue.pdv.dao;

import com.acougue.pdv.model.CustoMensal;
import com.acougue.pdv.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustoDAO {
    public void inserir(CustoMensal custo) {
        String sql = "INSERT INTO custo_operacional (descricao, valor, data) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, custo.getDescricao());
            stmt.setDouble(2, custo.getValor());
            stmt.setString(3, custo.getData());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
