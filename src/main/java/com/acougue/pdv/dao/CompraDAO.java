package com.acougue.pdv.dao;

import com.acougue.pdv.db.Conexao;
import com.acougue.pdv.model.Compra;
import com.acougue.pdv.model.ItemCompra;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    public void salvar(Compra compra) {
        String sql = "INSERT INTO compra (fornecedor_id, produto_codigo, quantidade, valor_unitario, data) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, compra.getFornecedorId());
            stmt.setString(2, compra.getProdutoCodigo());
            stmt.setInt(3, compra.getQuantidade());
            stmt.setDouble(4, compra.getValorUnitario());
            stmt.setDate(5, Date.valueOf(compra.getData()));
            stmt.executeUpdate();

            String estoqueSql = "UPDATE produto SET estoque = estoque + ? WHERE codigo_barras = ?";
            try (PreparedStatement estoqueStmt = conn.prepareStatement(estoqueSql)) {
                estoqueStmt.setInt(1, compra.getQuantidade());
                estoqueStmt.setString(2, compra.getProdutoCodigo());
                estoqueStmt.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Compra> listar() {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT * FROM compra ORDER BY data DESC";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Compra(
                        rs.getInt("id"),
                        rs.getInt("fornecedor_id"),
                        rs.getString("produto_codigo"),
                        rs.getInt("quantidade"),
                        rs.getDouble("valor_unitario"),
                        rs.getDate("data").toLocalDate()
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<ItemCompra> listarItensPorPeriodoEFornecedor(LocalDate inicio, LocalDate fim, int fornecedorId) {
        List<ItemCompra> lista = new ArrayList<>();
        String sql = """
            SELECT c.quantidade, c.valor_unitario, c.data, p.nome AS produto
            FROM compra c
            JOIN produto p ON c.produto_codigo = p.codigo_barras
            WHERE c.data BETWEEN ? AND ? AND c.fornecedor_id = ?
            ORDER BY c.data DESC
            """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(inicio));
            stmt.setDate(2, Date.valueOf(fim));
            stmt.setInt(3, fornecedorId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String produto = rs.getString("produto");
                    int quantidade = rs.getInt("quantidade");
                    double preco = rs.getDouble("valor_unitario");
                    LocalDate data = rs.getDate("data").toLocalDate();

                    lista.add(new ItemCompra(produto, quantidade, preco, data));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
