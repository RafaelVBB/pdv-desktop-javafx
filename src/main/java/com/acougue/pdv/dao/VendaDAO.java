package com.acougue.pdv.dao;

import com.acougue.pdv.db.Conexao;
import com.acougue.pdv.model.ItemVenda;
import com.acougue.pdv.model.Venda;
import com.acougue.pdv.dto.FaturamentoDiaDTO;
import com.acougue.pdv.dto.ProdutoMaisVendidoDTO;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.acougue.pdv.dto.ItemVendaDetalhadoDTO;
public class VendaDAO {
    public List<ItemVendaDetalhadoDTO> listarItensDetalhados(LocalDate inicio, LocalDate fim, String formaPagamento, String busca) {
        List<ItemVendaDetalhadoDTO> lista = new ArrayList<>();
        String base = """
        SELECT v.data_hora, v.forma_pagamento,
               iv.produto_codigo, iv.nome_produto, iv.quantidade, iv.preco_unitario, iv.total,
               v.total AS total_venda
        FROM venda v
        JOIN item_venda iv ON iv.venda_id = v.id
        WHERE date(v.data_hora) BETWEEN ? AND ?
        """;

        StringBuilder sql = new StringBuilder(base);
        if (formaPagamento != null && !"Todos".equalsIgnoreCase(formaPagamento)) {
            sql.append(" AND v.forma_pagamento = ?");
        }
        if (busca != null && !busca.isBlank()) {
            sql.append(" AND (iv.produto_codigo LIKE ? OR iv.nome_produto LIKE ?)");
        }
        sql.append(" ORDER BY v.data_hora DESC");

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            ps.setString(idx++, inicio.toString());
            ps.setString(idx++, fim.toString());

            if (formaPagamento != null && !"Todos".equalsIgnoreCase(formaPagamento)) {
                ps.setString(idx++, formaPagamento);
            }
            if (busca != null && !busca.isBlank()) {
                String like = "%" + busca + "%";
                ps.setString(idx++, like);
                ps.setString(idx++, like);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new ItemVendaDetalhadoDTO(
                            rs.getString("data_hora"),
                            rs.getString("forma_pagamento"),
                            rs.getString("produto_codigo"),
                            rs.getString("nome_produto"),
                            rs.getInt("quantidade"),
                            rs.getDouble("preco_unitario"),
                            rs.getDouble("total"),
                            rs.getDouble("total_venda")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    public boolean salvarVendaComItens(Venda venda, List<ItemVenda> itens) {
        String sqlVenda = "INSERT INTO venda (data_hora, forma_pagamento, total) VALUES (?, ?, ?)";
        String sqlItem = "INSERT INTO item_venda (venda_id, produto_codigo, nome_produto, quantidade, preco_unitario, total) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlEstoque = "UPDATE produto SET estoque = estoque - ? WHERE codigo_barras = ?";

        try (Connection conn = Conexao.conectar()) {
            conn.setAutoCommit(false);

            int vendaId;
            try (PreparedStatement psVenda = conn.prepareStatement(sqlVenda, Statement.RETURN_GENERATED_KEYS)) {
                psVenda.setString(1, venda.getData().toString());
                psVenda.setString(2, venda.getFormaPagamento());
                psVenda.setDouble(3, venda.getTotal());
                psVenda.executeUpdate();

                try (ResultSet keys = psVenda.getGeneratedKeys()) {
                    if (keys.next()) {
                        vendaId = keys.getInt(1);
                    } else {
                        conn.rollback();
                        return false;
                    }
                }
            }

            try (PreparedStatement psItem = conn.prepareStatement(sqlItem);
                 PreparedStatement psEstoque = conn.prepareStatement(sqlEstoque)) {

                for (ItemVenda item : itens) {
                    psItem.setInt(1, vendaId);
                    psItem.setString(2, item.getCodigoBarras());
                    psItem.setString(3, item.getNomeProduto());
                    psItem.setInt(4, item.getQuantidade());
                    psItem.setDouble(5, item.getPrecoUnitario());
                    psItem.setDouble(6, item.getTotal());
                    psItem.addBatch();

                    psEstoque.setInt(1, item.getQuantidade());
                    psEstoque.setString(2, item.getCodigoBarras());
                    psEstoque.addBatch();
                }

                psItem.executeBatch();
                psEstoque.executeBatch();
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Venda> listarVendas() {
        List<Venda> lista = new ArrayList<>();
        String sql = "SELECT id, cliente_id, data_hora, forma_pagamento, total FROM venda ORDER BY data_hora DESC";
        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Venda(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        LocalDateTime.parse(rs.getString("data_hora")),
                        rs.getString("forma_pagamento"),
                        rs.getDouble("total")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public List<Venda> listarPorPeriodo(LocalDate inicio, LocalDate fim) {
        List<Venda> lista = new ArrayList<>();
        String sql = "SELECT id, cliente_id, data_hora, forma_pagamento, total FROM venda WHERE date(data_hora) BETWEEN ? AND ? ORDER BY data_hora DESC";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, inicio.toString());
            ps.setString(2, fim.toString());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Venda(
                            rs.getInt("id"),
                            rs.getInt("cliente_id"),
                            LocalDateTime.parse(rs.getString("data_hora")),
                            rs.getString("forma_pagamento"),
                            rs.getDouble("total")
                    ));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public double totalRecebido() {
        String sql = "SELECT SUM(total) AS soma FROM venda";
        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble("soma");
        } catch (Exception e) { e.printStackTrace(); }
        return 0.0;
    }

    public List<FaturamentoDiaDTO> faturamentoPorDia() {
        List<FaturamentoDiaDTO> lista = new ArrayList<>();
        String sql = "SELECT date(data_hora) AS dia, SUM(total) AS total_dia FROM venda GROUP BY date(data_hora) ORDER BY date(data_hora)";
        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new FaturamentoDiaDTO(rs.getString("dia"), rs.getDouble("total_dia")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public List<ProdutoMaisVendidoDTO> produtosMaisVendidos() {
        List<ProdutoMaisVendidoDTO> lista = new ArrayList<>();
        String sql = "SELECT iv.produto_codigo AS codigo, iv.nome_produto AS nome, SUM(iv.quantidade) AS qtd FROM item_venda iv GROUP BY iv.produto_codigo, iv.nome_produto ORDER BY qtd DESC LIMIT 10";
        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new ProdutoMaisVendidoDTO(
                        rs.getString("codigo"),
                        rs.getString("nome"),
                        rs.getInt("qtd")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }
}
