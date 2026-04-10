package actividades;

import java.util.Scanner;

public class AccesoSms {
    public static final java.util.logging.Logger LOG = java.util.logging.Logger.getLogger(AccesoSms.class.getName());
    public static void main(String[] args) {

        String usuarioCorrecto = "admin";
        String contrasenaCorrecta = "1234";
        int intentosUsuario = 3;
        int intentosCodigo = 2;
        int codigoAleatorio= (int)(Math.random() * 900+ 100);

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < intentosUsuario; i++) {
            LOG.info("Ingrese su usuario: ");
            String usuarioIngresado = scanner.nextLine();
            LOG.info("Ingrese su contraseña: ");
            String contrasenaIngresada = scanner.nextLine();

            if (usuarioIngresado.equals(usuarioCorrecto) && contrasenaIngresada.equals(contrasenaCorrecta)) {
                LOG.info("Usuario y contraseña correctos. Se ha enviado un código SMS a tu teléfono.");
                LOG.info("Código SMS: " + codigoAleatorio); // aca lo pongo solo para probar profe. Esto no se muestra

                for (int j = 0; j < intentosCodigo; j++) {
                    LOG.info("Ingrese el código SMS: ");
                    int codigoIngresado = scanner.nextInt();

                    if (codigoIngresado == codigoAleatorio) {
                        LOG.info("¡Acceso concedido!");
                        return;
                    } else {
                        LOG.info("Código incorrecto. Inténtalo de nuevo.");
                    }
                }
                LOG.info("Has agotado tus intentos para ingresar el código SMS. Acceso denegado.");
                return;
            } else {
                LOG.info("Usuario o contraseña incorrectos. Inténtalo de nuevo.");
            }
        }
         if (intentosUsuario == 0) {
             LOG.info("Has agotado tus intentos para ingresar el usuario y contraseña. Acceso denegado.");
         }

    }
}
