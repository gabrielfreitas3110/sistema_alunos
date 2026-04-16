package model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa {
    private String matricula;
    private List<Double> notas = new ArrayList<>(1);
    private Double media;
    private String status;

    public Aluno() {
    }

    public Aluno(String matricula, List<Double> notas, Double media) {
        this.matricula = matricula;
        this.notas = notas;
        this.media = media;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public List<Double> getNotas() {
        return notas;
    }

    public void addNota(double nota) {
        this.notas.add(nota);
    }

    public void removerNota(double nota) {
        this.notas.remove(nota);
    }

    public Double getMedia() {
        return media;
    }

    protected void setMedia (double media) {
        this.media = media;
    }

    public void calculaMedia() {
        double somaNotas = 0.0;
        /*
        for(int i=0; i < this.notas.size(); i++) {
            somaNotas = this.notas.get(i);
        }
        */

        for(Double nota : this.notas) {
            //somaNotas = somaNotas + nota;
            somaNotas += nota;
        }

        this.media = somaNotas / this.notas.size();

    }

    public String getStatus() {
        return this.status;
    }

    protected void setStatus(String status) {
        this.status = status;
    }

    public void verificarAprovacao() {
        if(this.media >= 6.0) {
            this.status = "APROVADO";
        } else if (this.media >= 5.0 && this.media < 6.0) {
            this.status = "RECUPERAÇÃO";
        } else {
            this.status = "REPROVADO";
        }
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "id= '" + this.getId() + '\'' +
                "nome= '" + this.getNome() + '\'' +
                "matricula='" + matricula + '\'' +
                ", notas=" + notas +
                ", media=" + String.format("%.2f", media) +
                ", status='" + status + '\'' +
                '}';
    }
}
