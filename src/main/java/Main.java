import model.Aluno;
import model.AlunoX;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Aluno> alunos = new ArrayList<>();

        Aluno a1 = new Aluno();
        a1.setId(1L);
        a1.setNome("Gabriel");
        a1.setMatricula("20152040070288");
        a1.addNota(7.0);
        a1.addNota(6.5);
        a1.addNota(7.5);
        a1.addNota(8.0);

        AlunoX a2 = new AlunoX();
        a2.setId(2L);
        a2.setNome("Gabriel 2");
        a2.setMatricula("20251040030277");
        a2.addNota(7.0);
        a2.addNota(6.5);
        a2.addNota(7.5);
        a2.addNota(8.0);

        Aluno a3 = new Aluno();
        a3.setId(3L);
        a3.setNome("Jander");
        a3.setMatricula("20140020199");
        a3.addNota(8.5);
        a3.addNota(8.4);
        a3.addNota(7.5);
        a3.addNota(7.9);

        Aluno a4 = new Aluno();
        a4.setId(4L);
        a4.setNome("Enoch");
        a4.setMatricula("20140031125");
        a4.addNota(7.3);
        a4.addNota(8.8);
        a4.addNota(6.9);
        a4.addNota(9.1);

        AlunoX a5 = new AlunoX();
        a5.setId(5L);
        a5.setNome("Teste 1");
        a5.setMatricula("1234567890");
        a5.addNota(5.5);
        a5.addNota(5.1);
        a5.addNota(4.3);
        a5.addNota(6.8);

        AlunoX a6 = new AlunoX();
        a6.setId(6L);
        a6.setNome("Teste 2");
        a6.setMatricula("0987654321");
        a6.addNota(5.0);
        a6.addNota(4.3);
        a6.addNota(4.2);
        a6.addNota(4.2);

        alunos.add(a1);
        alunos.add(a2);
        alunos.add(a3);
        alunos.add(a4);
        alunos.add(a5);
        alunos.add(a6);


        System.out.println("---------LISTAGEM GERAL---------");
        for(Aluno a : alunos) {
            a.calculaMedia();
            a.verificarAprovacao();
            System.out.println(a);
        }

        System.out.println("---------LISTAGEM APROVADOS---------");
        for(Aluno a : alunos) {
           if(a.getStatus() == "APROVADO")
            System.out.println(a);
        }

        System.out.println("---------LISTAGEM RECUPERAÇÃO---------");
        for(Aluno a : alunos) {
            if(a.getStatus().equals("RECUPERAÇÃO"))
                System.out.println(a);
        }

        System.out.println("---------LISTAGEM REPROVADO---------");
        for(Aluno a : alunos) {
            if(a.getStatus().equals("REPROVADO"))
                System.out.println(a);
        }

        //alunos.sort(Comparator.comparing(Aluno::getNome));
        alunos.sort((x1, x2) -> Double.compare(x2.getMedia(), x1.getMedia()));
        System.out.println("---------LISTAGEM ORDEM MEDIA---------");
        for(Aluno a : alunos) {
            a.calculaMedia();
            a.verificarAprovacao();
            System.out.println(a);
        }
    }
}
