package com.acougue.pdv.dao;

import com.acougue.pdv.db.Conexao;
import com.acougue.pdv.model.Estoque;
import com.acougue.pdv.model.EstoqueItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstoqueDAO {

    public void registrarEntrada(int produtoId, double quantidade) {
        String sql = "INSERT INTO estoque (produto_id, quantidade) VALUES (?, ?) " +
                "ON CONFLICT(produto_id) DO UPDATE SET quantidade = quantidade + excluded.quantidade";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, produtoId);
            stmt.setDouble(2, quantidade);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void baixarEstoque(int produtoId, double quantidade) {
        String sql = "UPDATE estoque SET quantidade = quantidade - ? WHERE produto_id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, quantidade);
            stmt.setInt(2, produtoId);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Estoque> listar() {
        List<Estoque> lista = new ArrayList<>();
        String sql = "SELECT e.produto_id, p.nome, e.quantidade FROM estoque e " +
                "JOIN produto p ON e.produto_id = p.id ORDER BY p.nome";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Estoque(
                        rs.getInt("produto_id"),
                        rs.getString("nome"),
                        rs.getDouble("quantidade")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void salvar(EstoqueItem item) {
        String sql = "INSERT INTO estoque (produto_id, quantidade) VALUES (?, ?) " +
                "ON CONFLICT(produto_id) DO UPDATE SET quantidade = quantidade + excluded.quantidade";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, item.getProdutoId());
            stmt.setDouble(2, item.getQuantidade());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
