package actividades;

import java.util.Scanner;
import java.util.logging.Logger;

public class PinBancario {

    public static final Logger LOG = Logger.getLogger(PinBancario.class.getName());
    public static void main(String[] args) {

        int pinCorrecto = 1234;
        int intentos = 3;
        boolean bloqueada = false;

        Scanner scanner = new Scanner(System.in);


            for (int i = 0; i < intentos; i++) {
                LOG.info("Introduzca tu PIN: ");
                int intentoUsuario = scanner.nextInt();


                if (intentoUsuario == pinCorrecto) {
                    LOG.info("PIN correcto. Acceso concedido.");
                    break;
                } else {
                    if (i == intentos - 1) {
                        bloqueada = true;
                        break;
                    }else {
                        LOG.info("PIN incorrecto. Inténtalo de nuevo.");
                    }

                }


            }

            if (bloqueada) {
                LOG.info("Tarjeta bloqueada. Has agotado tus intentos.");
            }



    }

}
