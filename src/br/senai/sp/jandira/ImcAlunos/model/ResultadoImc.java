package br.senai.sp.jandira.ImcAlunos.model;

import java.util.Scanner;

public class ResultadoImc {
    String nomeAluno;
    double resultado;
    double peso;
    double altura;

public void obterDados() {
    Scanner leitor = new Scanner(System.in);

    System.out.println("----------------------------");

    //Obtendo o nome dos alunos da academia
    System.out.print("Digite seu nome: ");
    nomeAluno = leitor.nextLine();

    //Obtendo o peso do(a) aluno(a)
    System.out.print("Digite seu peso em (em kg): ");
    peso = leitor.nextDouble();

    //Obtendo a altura do(a) aluno(a)
    System.out.print("Digite sua altura em (em metros): ");
    altura = leitor.nextDouble();

    calcularImc();

}

public void calcularImc() {
    resultado = peso / (altura * altura);

    exibirResultado();
}

public void exibirResultado(){
    if (resultado < 18.5) {
        System.out.println("---RESULTADO---");
        System.out.println(nomeAluno + " seu IMC é " + resultado);
        System.out.println("Status: Você está abaixo do peso");

    } else if (resultado > 18.5 && resultado < 25.0) {
        System.out.println("---RESULTADO---");
        System.out.println(nomeAluno + " seu IMC é " + resultado);
        System.out.println("Status: Você está com o peso ideal, parabéns!");

    } else if (resultado >= 25.0 && resultado < 30.0) {
        System.out.println("---RESULTADO---");
        System.out.println(nomeAluno + " seu IMC é " + resultado);
        System.out.println("Status: Você está levemente acima do peso, cuidado.");

    } else if(resultado >= 30 && resultado <35) {
        System.out.println("---RESULTADO---");
        System.out.println(nomeAluno + " seu IMC é " + resultado);
        System.out.println("Status: Você está com Obesidade Grau 1.");

    } else if (resultado >= 35 && resultado <40) {
        System.out.println("---RESULTADO---");
        System.out.println(nomeAluno + " seu IMC é " + resultado);
        System.out.println("Status: Você está com Obesidade Grau 2 (Severa).");

    } else {
        System.out.println("---RESULTADO---");
        System.out.println(nomeAluno + " seu IMC é " + resultado);
        System.out.println("Status: Você está com Obesidade Grau 3 (Mórbida).");

    }

}
















}

