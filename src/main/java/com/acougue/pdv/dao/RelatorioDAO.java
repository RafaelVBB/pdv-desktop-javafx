package com.acougue.pdv.dao;

import com.acougue.pdv.controller.RelatorioProdutosController.ProdutoRelatorio;
import com.acougue.pdv.db.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class RelatorioDAO {

    public Map<String, ProdutoRelatorio> relatorioPorProduto(LocalDate inicio, LocalDate fim) {
        Map<String, ProdutoRelatorio> mapa = new LinkedHashMap<>();
        String sql = """
            SELECT p.nome, SUM(iv.quantidade) as qtd, SUM(iv.subtotal) as total
            FROM item_venda iv
            JOIN produto p ON iv.produto_id = p.id
            JOIN venda v ON iv.venda_id = v.id
            WHERE date(v.data) BETWEEN ? AND ?
            GROUP BY p.nome
            ORDER BY total DESC
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, inicio.toString());
            stmt.setString(2, fim.toString());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String nome = rs.getString("nome");
                double qtd = rs.getDouble("qtd");
                double total = rs.getDouble("total");
                mapa.put(nome, new ProdutoRelatorio(nome, qtd, total));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return mapa;
    }
}
