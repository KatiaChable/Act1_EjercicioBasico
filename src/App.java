import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de candidatos:");
        int cantidad = teclado.nextInt();

        Urna urna = new Urna(cantidad);

        int numero;

        System.out.println("Ingrese numero del candidato (1-" + cantidad + ")");
        System.out.println("Presione 0 para finalizar");

        numero = teclado.nextInt();

        while (numero != 0) {

            urna.registrarVoto(numero);
            numero = teclado.nextInt();
        }

        System.out.println("\n----- RESULTADOS -----");
        urna.mostrarResultados();

        teclado.close();
    }
}
