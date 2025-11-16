package com.acougue.pdv.dao;

import com.acougue.pdv.db.Conexao;
import com.acougue.pdv.model.Fiado;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FiadoDAO {
    public double totalFiadoPendente() {
        String sql = "SELECT SUM(valor) FROM fiado WHERE pago = 0";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public void salvar(Fiado fiado) {
        String sql = "INSERT INTO fiado (cliente_id, nome, valor, data_venda, vencimento, pago) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, fiado.getClienteId());
            stmt.setString(2, fiado.getNome());
            stmt.setDouble(3, fiado.getValor());
            stmt.setString(4, fiado.getDataVenda().toString());
            stmt.setString(5, fiado.getVencimento().toString());
            stmt.setBoolean(6, fiado.isPago());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Fiado> listarPendentes() {
        List<Fiado> lista = new ArrayList<>();
        String sql = "SELECT * FROM fiado WHERE pago = 0 ORDER BY vencimento";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Fiado(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        rs.getString("nome"),
                        rs.getDouble("valor"),
                        LocalDate.parse(rs.getString("data_venda")),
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
        String sql = "UPDATE fiado SET pago = 1 WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
