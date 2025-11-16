package com.acougue.pdv.model;

public class Usuario {
    private int id;
    private String login;
    private String senha;
    private String nome;

    public Usuario(int id, String login, String senha, String nome) {
        this.id = id;
        this.login = login;
        this.senha = senha;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getLogin() { return login; }
    public String getSenha() { return senha; }
    public String getNome() { return nome; }
}
