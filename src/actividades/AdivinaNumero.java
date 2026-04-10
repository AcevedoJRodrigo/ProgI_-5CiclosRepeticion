package actividades;

import java.util.Scanner;
import java.util.logging.Logger;


public class AdivinaNumero {
    public static final Logger LOG= Logger.getLogger(AdivinaNumero.class.getName());
    public static void main(String[] args) {


        int numeroSecreto = (int) (Math.random() * 10) + 1;
        int intentos = 5;
        boolean adivinado = false;
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < intentos; i++) {
            LOG.info("Adivina el número (entre 1 y 10): ");
            int intentoUsuario = scanner.nextInt();

            if (intentoUsuario == numeroSecreto) {
                LOG.info("¡Felicidades! Has adivinado el número.");
                adivinado = true;
                break;
            } else {
                LOG.info("Número incorrecto. Inténtalo de nuevo.");
            }
        }

        if (!adivinado) {
            LOG.info("Lo siento, has agotado tus intentos. El número correcto era: " + numeroSecreto);
        }

    }
}