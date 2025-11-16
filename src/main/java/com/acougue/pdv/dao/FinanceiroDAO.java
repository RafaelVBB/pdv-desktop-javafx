package com.acougue.pdv.dao;

import com.acougue.pdv.db.Conexao;
import com.acougue.pdv.model.ContaFinanceira;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FinanceiroDAO {

    public List<ContaFinanceira> listarPorTipo(String tipo) {
        List<ContaFinanceira> lista = new ArrayList<>();
        String sql = "SELECT * FROM financeiro WHERE tipo = ? ORDER BY vencimento";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tipo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new ContaFinanceira(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("nome"),
                        rs.getDouble("valor"),
                        LocalDate.parse(rs.getString("vencimento")),
                        rs.getBoolean("pago")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void marcarComoPago(int id) {
        String sql = "UPDATE financeiro SET pago = 1 WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
