package aula2poo;

import aula1poo.Cliente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Funcionario funcionario = new Funcionario();
        funcionario.dadosFuncionario();
        funcionario.trabalhaNoite();

        Maquina maquina = new Maquina();
        maquina.formulario();
        maquina.statusOnOff();
        System.out.println(maquina.toString());
    }
}
