package com.acougue.pdv.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class RelatoriosController {

    @FXML private TabPane tabPane;
    @FXML private Tab tabResumido;
    @FXML private Tab tabDetalhado;

    @FXML
    public void initialize() {
        try {
            Parent resumo = FXMLLoader.load(getClass().getResource("/fxml/relatorio_vendas.fxml"));
            tabResumido.setContent(resumo);
        } catch (Exception e) {
            e.printStackTrace();
            tabResumido.setText("Resumo (erro ao carregar)");
        }

        try {
            Parent detalhado = FXMLLoader.load(getClass().getResource("/fxml/historico_vendas.fxml"));
            tabDetalhado.setContent(detalhado);
        } catch (Exception e) {
            e.printStackTrace();
            tabDetalhado.setText("Detalhado (erro ao carregar)");
        }
    }
}
