package com.spring.aulaoSpring.sayajin1;

import java.util.ArrayList;
import java.util.List;

public class Alunos {
    private int matricula;
    private String nome;
    private List<Double> notasProvas = new ArrayList<>();
    private List<Double> notasTrabalhos = new ArrayList<>();

    public Alunos() {
    }

    public Alunos(int matricula, String nome, List<Double> notasProvas, List<Double> notasTrabalhos) {
        this.matricula = matricula;
        this.nome = nome;
        this.notasProvas = notasProvas;
        this.notasTrabalhos = notasTrabalhos;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Double> getNotasProvas() {
        return notasProvas;
    }

    public void setNotasProvas(List<Double> notasProvas) {
        this.notasProvas = notasProvas;
    }

    public List<Double> getNotasTrabalhos() {
        return notasTrabalhos;
    }

    public void setNotasTrabalhos(List<Double> notasTrabalhos) {
        this.notasTrabalhos = notasTrabalhos;
    }
}
