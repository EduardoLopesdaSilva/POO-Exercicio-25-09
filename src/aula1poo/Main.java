package aula1poo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome;

        Conta conta;
        conta = new Conta();
        conta.setNumero(01);
        conta.titular = "Eduardo";
        conta.saldo = 110000;


        conta.imprimirDados();
        Conta conta2;
        conta2 = new Conta();
        conta2.informacao();
       conta2.imprimirDados();
       conta2.depositar();
       conta2.sacar();

       Cliente cliente = new Cliente();
        cliente.formulario();
        System.out.println(cliente.toString());

    }
}
