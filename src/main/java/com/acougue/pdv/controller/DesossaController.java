package com.acougue.pdv.controller;

import com.acougue.pdv.dao.DesossaDAO;
import com.acougue.pdv.dao.DesossaItemDAO;
import com.acougue.pdv.dao.EstoqueDAO;
import com.acougue.pdv.model.Desossa;
import com.acougue.pdv.model.DesossaItem;
import com.acougue.pdv.model.EstoqueItem;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DesossaController {

    @FXML private ComboBox<String> tipoEntradaBox;
    @FXML private TextField pesoEntradaField;
    @FXML private TextField custoTotalField;
    @FXML private DatePicker dataPicker;
    @FXML private TextField nomeCorteField;
    @FXML private TextField pesoCorteField;
    @FXML private TextField precoField;
    @FXML private CheckBox reaproveitadoBox;
    @FXML private DatePicker dataEntradaPicker;
    @FXML private TableView<DesossaItem> cortesTable;
    @FXML private TableColumn<DesossaItem, String> nomeCorteColumn;
    @FXML private TableColumn<DesossaItem, Double> pesoColumn;

    private final List<DesossaItem> cortes = new ArrayList<>();
    private final DesossaDAO desossaDAO = new DesossaDAO();
    private final DesossaItemDAO itemDAO = new DesossaItemDAO();
    private final EstoqueDAO estoqueDAO = new EstoqueDAO();

    @FXML
    public void initialize() {
        tipoEntradaBox.getItems().addAll("Novilha Casada", "Dianteiro", "Traseiro");
        dataPicker.setValue(LocalDate.now());
        dataEntradaPicker.setValue(LocalDate.now());

        nomeCorteColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNomeCorte()));
        pesoColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getPeso()).asObject());
    }

    @FXML
    public void adicionarCorte() {
        try {
            String nome = nomeCorteField.getText();
            double peso = Double.parseDouble(pesoCorteField.getText());

            DesossaItem item = new DesossaItem();
            item.setNomeCorte(nome);
            item.setPeso(peso);
            cortes.add(item);

            cortesTable.getItems().add(item);
            nomeCorteField.clear();
            pesoCorteField.clear();
        } catch (Exception e) {
            System.out.println("Erro ao adicionar corte: " + e.getMessage());
        }
    }

    @FXML
    public void salvarDesossa() {
        try {
            double pesoEntrada = Double.parseDouble(pesoEntradaField.getText());
            double custoTotal = Double.parseDouble(custoTotalField.getText());
            String tipoEntrada = tipoEntradaBox.getValue();
            LocalDate data = dataPicker.getValue();

            Desossa desossa = new Desossa();
            desossa.setTipoEntrada(tipoEntrada);
            desossa.setPesoEntrada(pesoEntrada);
            desossa.setCustoTotal(custoTotal);
            desossa.setData(data);

            int desossaId = desossaDAO.salvar(desossa);

            double custoMedio = calcularCustoMedioPorKg();
            double margemPadrao = 20.0;

            for (DesossaItem item : cortes) {
                item.setDesossaId(desossaId);
                itemDAO.salvar(item);

                double precoVenda = custoMedio * (1 + margemPadrao / 100);

                EstoqueItem estoque = new EstoqueItem();
                estoque.setProdutoId(0); // opcional, se necessário
                estoque.setNomeCorte(item.getNomeCorte());
                estoque.setPeso(item.getPeso());
                estoque.setPrecoVenda(precoVenda);
                estoque.setReaproveitado(reaproveitadoBox.isSelected());
                estoque.setDataEntrada(dataEntradaPicker.getValue());

                estoqueDAO.salvar(estoque);
            }

            cortes.clear();
            cortesTable.getItems().clear();
            pesoEntradaField.clear();
            custoTotalField.clear();
            tipoEntradaBox.getSelectionModel().clearSelection();
            nomeCorteField.clear();
            pesoCorteField.clear();
            precoField.clear();
            reaproveitadoBox.setSelected(false);
            dataEntradaPicker.setValue(LocalDate.now());

        } catch (Exception e) {
            System.out.println("Erro ao salvar desossa: " + e.getMessage());
        }
    }

    public double calcularCustoMedioPorKg() {
        double totalPeso = cortes.stream().mapToDouble(DesossaItem::getPeso).sum();
        double custoTotal = Double.parseDouble(custoTotalField.getText());
        return totalPeso == 0 ? 0 : custoTotal / totalPeso;
    }
}
