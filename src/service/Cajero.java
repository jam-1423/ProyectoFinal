package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Usuario;

public class Cajero {
    private Scanner scanner = new Scanner(System.in);
    private List<Usuario> usuarios;
    private Usuario usuarioActual;

    public Cajero() {
        usuarios = new ArrayList<>();
        usuarios.add(new Usuario("Juan Perez", 12345678, "4557880114239970", 1111, 5000));
        usuarios.add(new Usuario("Maria Lopez", 23456789, "4557880200986788", 2222, 800));
        usuarios.add(new Usuario("Carlos Ruiz", 34567890, "4557880367895543", 3333, 10900));
        usuarios.add(new Usuario("Lucia Gomez", 45678901, "4557880490085488", 4444, 150));
        usuarios.add(new Usuario("Pedro Sanchez", 56789012, "4557880532000599", 5555, 20));
        usuarios.add(new Usuario("Jhamir Martinez", 77065534, "4557880645541321",8888,9000));
    }

    private int leerEnteroSeguro(String mensaje) {
        int numero;
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
                break;
            } else {
                System.out.println("\n⚠ Entrada invalida. Por favor, ingrese un numero valido.\n");
                scanner.next();
            }
        }
        return numero;
    }

    private void presioneEnterParaContinuar() {
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine(); // Limpiar buffer
        scanner.nextLine(); // Esperar Enter
    }

    public void iniciar() {
        login();

        int opcion;
        do {
            System.out.println("\n╔═══════════════════════════════════════════════╗");
            System.out.println("║              !!!  BIENVENIDO  !!!             ║");
            System.out.println("║            ---  Menu Principal  ---           ║");
            System.out.println("║ 1. Consultar información                      ║");
            System.out.println("║ 2. Depositar dinero                           ║");
            System.out.println("║ 3. Retirar dinero                             ║");
            System.out.println("║ 4. Ver historial de transacciones             ║");
            System.out.println("║ 5. Salir                                      ║");
            System.out.println("╚═══════════════════════════════════════════════╝");

            opcion = leerEnteroSeguro("Seleccione la opcion de su preferencia: \n");

            switch (opcion) {
                case 1:
                    System.out.println(usuarioActual);
                    presioneEnterParaContinuar();
                    break;
                case 2:
                    new MenuDeposito(usuarioActual, scanner).ejecutar();
                    presioneEnterParaContinuar();
                    break;
                case 3:
                    new MenuRetiro(usuarioActual, scanner).ejecutar();
                    presioneEnterParaContinuar();
                    break;
                case 4:
                    new MenuHistorial(usuarioActual).ejecutar();
                    presioneEnterParaContinuar();
                    break;
                case 5:
                    System.out.println("\n╔═══════════════════════════════════════════════╗");
                    System.out.println("║    Gracias por preferir nuestros servicios.   ║");
                    System.out.println("╚═══════════════════════════════════════════════╝");
                    break;
                default:
                    System.out.println("\n⚠ Opcion no valida. Intente nuevamente.\n");
                    presioneEnterParaContinuar();
            }
        } while (opcion != 5);
    }

    private void login() {
        boolean autenticado = false;

        while (!autenticado) {
            System.out.println("+------------------------------------+");
            System.out.println("|            Iniciar Sesion          |");
            System.out.println("+------------------------------------+");
            int dni = leerEnteroSeguro("Ingrese su DNI: \n");
            int clave = leerEnteroSeguro("\nIngrese su clave de 4 dígitos: \n");

            for (Usuario usuario : usuarios) {
                if (usuario.getDni() == dni && usuario.getClave() == clave) {
                    usuarioActual = usuario;
                    autenticado = true;
                    break;
                }
            }

            if (!autenticado) {
                System.out.println("\n⚠ DNI o clave incorrectos. Intente de nuevo.\n");
            }
        }
    }
}
