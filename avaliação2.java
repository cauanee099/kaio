import java.util.Scanner;

public class avaliação2 {
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                double[] notas = new double[8]; // 8 notas anuais
                double[] bimestres = new double[4]; // médias bimestrais
                double[] semestres = new double[2]; // médias semestrais

                // Entrada das 8 notas
                for (int i = 0; i < 8; i++) {
                        System.out.print("Digite a nota " + (i + 1) + ": ");
                        notas[i] = sc.nextDouble();
                }

                // Cálculo das médias bimestrais (2 notas por bimestre)
                for (int i = 0; i < 4; i++) {
                        bimestres[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
                }

                // Cálculo das médias semestrais
                semestres[0] = (bimestres[0] + bimestres[1]) / 2; // 1º semestre
                semestres[1] = (bimestres[2] + bimestres[3]) / 2; // 2º semestre

                // Cálculo da média final
                double mediaFinal = (semestres[0] + semestres[1]) / 2;

                // Saída dos resultados
                System.out.println("\n--- RESULTADOS ---");
                for (int i = 0; i < 4; i++) {
                        System.out.printf("%dº Bimestre: %.1f%n", (i + 1), bimestres[i]);
                }
                for (int i = 0; i < 2; i++) {
                        System.out.printf("%dº Semestre: %.1f%n", (i + 1), semestres[i]);
                }
                System.out.printf("Média Final: %.1f%n", mediaFinal);
                

                sc.close();
        }
}

