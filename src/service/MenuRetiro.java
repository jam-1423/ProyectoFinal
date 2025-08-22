package service;

import java.util.Scanner;

import model.TipoTransaccion;
import model.Transaccion;
import model.Usuario;

public class MenuRetiro implements ITransaccion {
    private Usuario usuario;
    private Scanner scanner;

    public MenuRetiro(Usuario usuario, Scanner scanner) {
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
                System.out.println("⚠ Entrada invalida. Por favor, ingrese un numero valido.");
                scanner.next();
            }
        }
        return monto;
    }

    @Override
    public void ejecutar() {
        System.out.println("\n------------------------------------------------------");
        System.out.println("                  ...RETIRAR DINERO...");
        double monto = leerMontoSeguro("Ingrese monto a retirar: \n");
        if (monto <= usuario.getSaldo()) {
            usuario.setSaldo(usuario.getSaldo() - monto);
            usuario.agregarTransaccion(new Transaccion(TipoTransaccion.RETIRO, monto, "PEN", monto, usuario.getSaldo()));
            System.out.println("\nRetiro realizado con exito");
            System.out.println("------------------------------------------------------");

        } else {
            System.out.println("⚠ Saldo insuficiente.");
        }
    }
}
