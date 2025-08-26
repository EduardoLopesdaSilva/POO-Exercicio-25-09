package aula1poo;

import java.util.Date;
import java.util.Scanner;

public class Cliente {
    private String nome;
    private String cpf;
    private String telefone;
    private String dataNascimento;
    private String email;
    private String senha;

    //Getter and Setter - Nome

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    //Getter and Setter - CPF

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    //Getter and Setter - Telefone

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    //Getter and Setter - Senha

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    //Getter and Setter - Email

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //Getter and Setter - Data de Nascimento
    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento)
    {

    }
    // cliente.toString
    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", telefone='" + telefone + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", email='" + email + '\'' +
                ", senha='" + senha + '\'' +
                '}';
    }
    public void formulario(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nome ");
        setNome(scanner.next());
        System.out.println("Cpf: ");
        setCpf(scanner.next());
        System.out.println("Email: ");
        setEmail(scanner.next());
        System.out.println("Senha: ");
        setSenha(scanner.next());
        System.out.println("Telefone");
        setTelefone(scanner.next());
        System.out.println("Data de Nascimento");
        setDataNascimento(scanner.next());
    }
}

