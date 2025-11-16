package com.acougue.pdv.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    // Caminho absoluto para o banco de dados SQLite
    private static final String URL = "jdbc:sqlite:C:/Users/Usuário/Downloads/pdv-desktop-javafx/pdv.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
