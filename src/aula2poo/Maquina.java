package aula2poo;

import java.util.Scanner;

public class Maquina {
    private String nomeMaquina;
    private int capacidadeMaquinaHoras = 100;
    private String status = "Desligado";
    private int horasTrabalhadas;

    //Getter and Setter - Scanner


    public String getNomeMaquina() {
        return nomeMaquina;
    }

    public void setNomeMaquina(String nomeMaquina) {
        this.nomeMaquina = nomeMaquina;
    }

    public int getMaquinaHoras() {
        return capacidadeMaquinaHoras;
    }

    public void setMaquinaHoras(int maquinaHoras) {
        this.capacidadeMaquinaHoras = maquinaHoras;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    //Funções da Maquina
    public void formulario() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite qual é o nome da maquina: ");
        setNomeMaquina(scanner.next());
        System.out.println("Vc quer ligar ou Desligar a maquina?");
        setStatus(scanner.next());
        System.out.println("Quanto tempo trabalhou a maquina: ");
        setHorasTrabalhadas(scanner.nextInt());

    }


    public void statusOnOff() {
        if (status.equalsIgnoreCase("Desligar")) {
            status = "Desligado";
            capacidadeMaquinaHoras = capacidadeMaquinaHoras * horasTrabalhadas;
            System.out.println("maquina desligada");
        } else if (status.equalsIgnoreCase("Ligar")) {
            status = "Ligado";
            System.out.println("Maquina ligada");
        }


    }

    @Override
    public String toString() {
        return "Maquina{" +
                "nomeMaquina='" + nomeMaquina + '\'' +
                ", capacidadeMaquinaHoras=" + capacidadeMaquinaHoras +
                ", status='" + status + '\'' +
                ", horasTrabalhadas=" + horasTrabalhadas +
                '}';
    }
}



