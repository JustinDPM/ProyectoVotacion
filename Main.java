import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> votos = new ArrayList<>();

        int voto;
        int totalVotos = 0;

        System.out.println("Ingrese numero de candidato.");
        System.out.println("Ingrese 0 para terminar.");

    //Validaciones
    
        while (true) {

            voto = sc.nextInt();

            if (voto == 0)
                break;

            if (voto < 0) {
                System.out.println("Numero invalido.");
                continue;
            }

            while (votos.size() <= voto) {
                votos.add(0);
            }

            votos.set(voto, votos.get(voto) + 1);
            totalVotos++;
        }

        System.out.println("\nRESULTADOS:");

        for (int i = 1; i < votos.size(); i++) {

            if (votos.get(i) > 0) {

                double porcentaje = (votos.get(i) * 100.0) / totalVotos;

                System.out.printf("Candidato %d: %d votos (%.2f%%)%n",
                        i, votos.get(i), porcentaje);
            }
        }

        sc.close();
    }
}
