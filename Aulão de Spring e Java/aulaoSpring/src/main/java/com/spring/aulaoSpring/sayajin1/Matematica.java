package com.spring.aulaoSpring.sayajin1;

import java.util.ArrayList;
import java.util.List;

public class Matematica {
    private static final double media = 2.0;
    List<Alunos> alunos = new ArrayList<>();

    public double media(Alunos alunos){
        double mediaFinal;
        double somaNotasProvas = 0;
        double somaNotasTrabalhos = 0;
        int quantidadeNotas = alunos.getNotasProvas().size() + alunos.getNotasTrabalhos().size();
        for (int i = 0 ; i < alunos.getNotasProvas().size(); i++){
            somaNotasProvas += alunos.getNotasProvas().get(i);
        }
        for (int i = 0 ; i < alunos.getNotasTrabalhos().size(); i++){
            somaNotasTrabalhos += alunos.getNotasTrabalhos().get(i);
        }

        mediaFinal = (somaNotasProvas + somaNotasTrabalhos)/quantidadeNotas;

        return mediaFinal;
    }

    public double notaFinal(Alunos alunos){
        double somaNotasProvas = 0;
        double somaNotasTrabalhos = 0;
        int quantidadeNotas = alunos.getNotasProvas().size() + alunos.getNotasTrabalhos().size();
        for (int i = 0 ; i < alunos.getNotasProvas().size(); i++){
            somaNotasProvas += alunos.getNotasProvas().get(i);
        }
        for (int i = 0 ; i < alunos.getNotasTrabalhos().size(); i++){
            somaNotasTrabalhos += alunos.getNotasTrabalhos().get(i);
        }

        double mediaFinal = (somaNotasProvas + somaNotasTrabalhos)/quantidadeNotas;

        if (mediaFinal > media){
            return 0.0;
        }else {
            return media - mediaFinal;
        }

    }
}
