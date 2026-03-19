package br.mackenzie.lab_7.model;

public class Cracha {

    private int id;
    private int funcionarioId;
    private String codigo;

    public Cracha() {
    }

    public Cracha(int id, int funcionarioId, String codigo) {
        this.id = id;
        this.funcionarioId = funcionarioId;
        this.codigo = codigo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFuncionarioId() {
        return funcionarioId;
    }

    public void setFuncionarioId(int funcionarioId) {
        this.funcionarioId = funcionarioId;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}