import java.util.ArrayList;

public class Urna {

    private ArrayList<Integer> votos;
    private int totalVotos;

    public Urna(int cantidadCandidatos) {

        votos = new ArrayList<Integer>();
        totalVotos = 0;

        int i;
        for (i = 0; i < cantidadCandidatos; i++) {
            votos.add(0);
        }
    }

    public void registrarVoto(int candidato) {

        if (candidato > 0 && candidato <= votos.size()) {

            int actuales = votos.get(candidato - 1);
            votos.set(candidato - 1, actuales + 1);
            totalVotos = totalVotos + 1;

        } else {
            System.out.println("El candidato no es valido");
        }
    }

    public void mostrarResultados() {

        if (totalVotos == 0) {
            System.out.println("No se encontraron votos");
            return;
        }

        int i;
        for (i = 0; i < votos.size(); i++) {

            double porcentaje = (double) votos.get(i) * 100 / totalVotos;

            System.out.println("Candidato " + (i + 1) + ": "
                    + votos.get(i) + " votos - "
                    + porcentaje + "%");
        }
    }
}
