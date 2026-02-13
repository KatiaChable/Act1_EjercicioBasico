import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.println("Número de candidatos: ");
        int cantidad = keyboard.nextInt();

        Urna urna = new Urna(cantidad);

        int numero;

        System.out.println("Ingrese numero del candidato (1-" + cantidad + ")");
        System.out.println("Presione 0 para finalizar la votación");

        numero = keyboard.nextInt();

        while (numero != 0) {

            urna.registrarVoto(numero);
            numero = keyboard.nextInt();
        }

        System.out.println("\n RESULTADOS DE LA VOTACIÓN");
        urna.mostrarResultados();

        keyboard.close();
    }
}
