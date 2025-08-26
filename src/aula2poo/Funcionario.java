package aula2poo;

import java.util.Scanner;

public class Funcionario {
    Scanner scanner = new Scanner(System.in);

    private String nome;
    private double matricula;
    private String turno;
    private double salarioBase;

        //Funções do Funcionario

    public void dadosFuncionario() {// funcionario.dadosFuncionario();
            System.out.println("*** Funcionario ");
            System.out.println("Nome: " + this.nome);
            System.out.println("Sua Matricula: " + this.matricula);
            System.out.println("Digite o seu turno: Manhã,Tarde ou Noite");
            System.out.println("Seu Salario Base: " + this.salarioBase);
    }
    public void trabalhaNoite () {
    if (turno.equalsIgnoreCase("noite")) {
        salarioBase = salarioBase * 1.2;
        }
    }
    //Getter and Setter - Scanner


    public Scanner getScanner() {
        return scanner;
    }

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    public double getMatricula() {
        return matricula;
    }

    public void setMatricula(double matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "scanner=" + scanner +
                ", nome='" + nome + '\'' +
                ", matricula=" + matricula +
                ", turno='" + turno + '\'' +
                ", salarioBase=" + salarioBase +
                '}';
    }
}
