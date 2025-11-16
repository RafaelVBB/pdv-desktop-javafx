package com.acougue.pdv.model;

import javafx.beans.property.*;

public class VendaResumo {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty data = new SimpleStringProperty();
    private final DoubleProperty total = new SimpleDoubleProperty();

    public VendaResumo(int id, String data, double total) {
        this.id.set(id);
        this.data.set(data);
        this.total.set(total);
    }

    public IntegerProperty idProperty() { return id; }
    public StringProperty dataProperty() { return data; }
    public DoubleProperty totalProperty() { return total; }
}
