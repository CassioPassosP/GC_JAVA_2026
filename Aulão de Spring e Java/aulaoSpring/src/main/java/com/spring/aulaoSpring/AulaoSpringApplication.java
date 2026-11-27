package com.spring.aulaoSpring;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SpringBootApplication
public class AulaoSpringApplication {

	public static void main(String[] args) {
		List<Double> notasProvas = new ArrayList<>();
		List<Double> notasTrabalhos = new ArrayList<>();
		Matematica matematica = new Matematica();

		notasProvas.add(2.0);
		notasProvas.add(2.0);
		notasTrabalhos.add(2.0);
		Alunos aluno = new Alunos(1, "Cassio",notasProvas, notasTrabalhos);

		System.out.println("A media de " + aluno.getNome() + " e : " + matematica.media(aluno));

		System.out.println("Falta : " + matematica.notaFinal(aluno) + " para a prova final");

	}

}
