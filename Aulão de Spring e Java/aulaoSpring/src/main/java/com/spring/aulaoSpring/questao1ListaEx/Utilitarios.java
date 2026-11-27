package com.spring.aulaoSpring.questao1ListaEx;

public class Utilitarios {
    public void duplica(Repositorio A, Repositorio B){
        B.guarda(A.primeiro());
        B.guarda(A.proximo());
    }

    public void diferenca(Repositorio A, Repositorio B, Repositorio C){
        if(!A.primeiro().equals(B.primeiro())){
            C.guarda(A.primeiro());
        } else if(!A.primeiro().equals(B.proximo())) {
            C.guarda(A.proximo());
        }
    }
}
