package Classes;

import java.util.ArrayList;
import java.util.List;

public class Colaborador {
    private int id;
    private String nome;
    private int idade;
    private List<Departamento> departamentos;
    private Funcao funcao;

    public Colaborador() {
        this.departamentos = new ArrayList<>();
    }

    public Colaborador(int id, String nome, int idade, List<Departamento> departamentos, Funcao funcao) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.departamentos = departamentos;
        this.funcao = funcao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public List<Departamento> getDepartamentos() {
        return departamentos;
    }

    public void setDepartamentos(List<Departamento> departamentos) {
        this.departamentos = departamentos;
    }

    public Funcao getFuncao() {
        return funcao;
    }

    public void setFuncao(Funcao funcao) {
        this.funcao = funcao;
    }
}
