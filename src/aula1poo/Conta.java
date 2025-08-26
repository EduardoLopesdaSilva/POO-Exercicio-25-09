package aula1poo;
//servi de molde

import java.util.Scanner;

public class Conta {
    Scanner scanner = new Scanner(System.in);

    private int numero;
    private String senha;

    String titular;
    double saldo;

    //Getter - Pegar o conteudo da variável


    public int getNumero() {
        return numero;
    }

    // Setter - setar o conteudo(declarar)

    public void setNumero(int numero){
        this.numero = numero;
    }

    //Getter and Setter - titular

    public Scanner getTitular() {
        return scanner;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    //Getter and Setter - Saldo

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Getter and Setter - Scanner


    public Scanner getScanner() {
        return scanner;
    }

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    //Funções da conta

    public void imprimirDados() {//conta.imprimirDados():
        System.out.println("*** Dados da Conta");
        System.out.println("Numero: " + this.numero);
        System.out.println("Titular: " + this.titular);
        System.out.println("Saldo: " + this.saldo);
    }

    public void depositar(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantos reais vc quer depositar: ");
        double  valorDeposito = scanner.nextDouble();
        this.saldo += valorDeposito;
        System.out.println("Saldo atual: " + this.saldo);

    }

    public void sacar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantos reais vc quer sacar: ");
        double valorSacar = scanner.nextDouble();
        if (valorSacar > this.saldo) {
            System.out.println("Valor Invalido");
        } else if (valorSacar <= this.saldo)
            this.saldo -= valorSacar;
        System.out.println("Saldo atual: " + this.saldo);

    }

    public void informacao(){
        System.out.println("Digite o numero da conta: ");
        this.numero = scanner.nextInt();

        System.out.println("Digite o titular da conta");
        this.titular = scanner.next();

        this.saldo = 0;

    }
}
