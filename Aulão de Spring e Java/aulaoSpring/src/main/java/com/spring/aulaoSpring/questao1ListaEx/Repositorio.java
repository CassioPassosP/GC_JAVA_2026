package com.spring.aulaoSpring.questao1ListaEx;

public interface Repositorio {
    void guarda(Pessoa pessoa);
    Pessoa recupera(String cpf);
    Pessoa primeiro();
    Pessoa proximo();
}
