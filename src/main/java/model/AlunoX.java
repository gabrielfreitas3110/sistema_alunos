package model;

import java.util.List;

public class AlunoX extends Aluno {
    private double notaExtra = 0.5;

    public AlunoX() {

    }

    public AlunoX(double notaExtra) {
        this.notaExtra = notaExtra;
    }

    public AlunoX(String matricula, List<Double> notas, Double media, double notaExtra) {
        super(matricula, notas, media);
        this.notaExtra = notaExtra;
    }

    public double getNotaExtra() {
        return notaExtra;
    }

    public void setNotaExtra(double notaExtra) {
        this.notaExtra = notaExtra;
    }

    public void calculaMedia() {
        double somaNotas = 0.0;
        /*
        for(int i=0; i < this.notas.size(); i++) {
            somaNotas = this.notas.get(i);
        }
        */

        for(Double nota : this.getNotas()) {
            //somaNotas = somaNotas + nota;
            somaNotas += nota;
        }

        double media = somaNotas / this.getNotas().size();
        this.setMedia(media + this.notaExtra);

    }

    public void verificarAprovacao() {
        if(this.getMedia() >= 6.0) {
            this.setStatus("APROVADO");
        } else if (this.getMedia() >= 5.0 && this.getMedia() < 6.0) {
            this.setStatus("RECUPERAÇÃO");
        } else {
            this.setStatus("REPROVADO");
        }
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "id= '" + this.getId() + '\'' +
                "nome= '" + this.getNome() + '\'' +
                "matricula='" + getMatricula() + '\'' +
                ", notas=" + getNotas() +
                ", media=" + String.format("%.2f", getMedia()) +
                ", status='" + getStatus() + '\'' +
                '}';
    }
}
