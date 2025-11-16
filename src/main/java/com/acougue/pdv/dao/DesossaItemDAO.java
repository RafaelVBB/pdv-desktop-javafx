package com.acougue.pdv.dao;

import com.acougue.pdv.model.DesossaItem;
import com.acougue.pdv.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DesossaItemDAO {
    public void salvar(DesossaItem item) {
        String sql = "INSERT INTO desossa_item (desossa_id, nome_corte, peso) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, item.getDesossaId());
            stmt.setString(2, item.getNomeCorte());
            stmt.setDouble(3, item.getPeso());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
