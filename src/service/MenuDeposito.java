package service;

import java.util.Scanner;

import model.TipoTransaccion;
import model.Transaccion;
import model.Usuario;

public class MenuDeposito implements ITransaccion {
    private Usuario usuario;
    private Scanner scanner;

    public MenuDeposito(Usuario usuario, Scanner scanner) {
        this.usuario = usuario;
        this.scanner = scanner;
    }

    private double leerMontoSeguro(String mensaje) {
        double monto;
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextDouble()) {
                monto = scanner.nextDouble();
                if (monto > 0) break;
                else System.out.println("⚠ El monto debe ser mayor que 0.");
            } else {
                System.out.println("⚠ Entrada inválida. Por favor, ingrese un número válido.");
                scanner.next();
            }
        }
        return monto;
    }

    @Override
    public void ejecutar() {
        System.out.println("╔═══════════════════════════════════════════════╗");
        System.out.println("║             --- MENU DEPOSITO ---             ║");
        System.out.println("║ 1. Depositar dinero en soles                  ║");
        System.out.println("║ 2. Depositar en otra divisa(USD, EUR, MXN)    ║");
        System.out.println("╚═══════════════════════════════════════════════╝");

        int opcion = 0;
        while (opcion < 1 || opcion > 2) {
            System.out.print("Seleccione la opcion de su preferencia: \n");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                if (opcion < 1 || opcion > 2) {
                    System.out.println("\n⚠ Opción invalida\n");
                }
            } else {
                System.out.println("\n⚠ Entrada invalida\n");
                scanner.next();
            }
        }

        if (opcion == 1) {
            double monto = leerMontoSeguro("\nIngrese su monto a depositar en soles: \n");
            usuario.setSaldo(usuario.getSaldo() + monto);
            usuario.agregarTransaccion(new Transaccion(TipoTransaccion.DEPOSITO, monto, "PEN", monto, usuario.getSaldo()));
            System.out.println("-----Deposito realizado con exito-----");
        } else {
            System.out.print("\nIngrese la divisa de su eleccion (USD, EUR, MXN): \n");
            String moneda = scanner.next().toUpperCase();
            double monto = leerMontoSeguro("\nIngrese monto en " + moneda + ": \n");
            double montoSoles = ConversionMoneda.convertirASoles(monto, moneda);
            usuario.setSaldo(usuario.getSaldo() + montoSoles);
            usuario.agregarTransaccion(new Transaccion(TipoTransaccion.DEPOSITO, monto, moneda, montoSoles, usuario.getSaldo()));
            System.out.println("\n-------Deposito realizado con exito----------");
            System.out.println("El monto ya convertido fue de: S/." + montoSoles + " nuevos soles.");

        }
    }
}
