package com.acougue.pdv.dao;

import com.acougue.pdv.model.Desossa;
import com.acougue.pdv.util.DBUtil;

import java.sql.*;

public class DesossaDAO {
    public int salvar(Desossa d) {
        String sql = "INSERT INTO desossa (data, tipo_entrada, peso_entrada, custo_total) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, d.getData().toString());
            stmt.setString(2, d.getTipoEntrada());
            stmt.setDouble(3, d.getPesoEntrada());
            stmt.setDouble(4, d.getCustoTotal());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
