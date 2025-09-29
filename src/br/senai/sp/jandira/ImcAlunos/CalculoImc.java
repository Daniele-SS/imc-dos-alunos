package br.senai.sp.jandira.ImcAlunos;

import br.senai.sp.jandira.ImcAlunos.model.ResultadoImc;

public class CalculoImc {
    public static void main(String[] args) {
        System.out.println("***CALCULADORA DE IMC DOS ALUNOS***");

        ResultadoImc resultadoImc = new ResultadoImc();
        resultadoImc.obterDados();

    }
}
