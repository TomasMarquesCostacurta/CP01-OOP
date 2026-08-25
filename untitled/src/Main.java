public class Main {
public static void main(String[] args) {
        Plano plano01 = new Plano();
        plano01.nomePlano = "Plano01";
        plano01.duracaoMes = 12;
        plano01.valorMensal = 500;

        Exercicios exercicio01 = new Exercicios();
        exercicio01.carga = 20;
        exercicio01.nome = "exercicio tal";
        exercicio01.numeroReps = 12;
        exercicio01.quantSeries = 3;



        Treino treino01 = new Treino();
        treino01.nomeTreino = "Treino01";
        treino01.codigoID = 5444;
        treino01.objetivo = "lorem ipsum";
        treino01.exercicios.add(exercicio01);

        Aluno aluno01 = new Aluno();
        aluno01.nome = "Tomás";
        aluno01.cpf = "54855581860";
        aluno01.matricula = 84527;
        aluno01.planos.add(plano01);
        aluno01.treinos.add(treino01);

    }
}

