package service;

import model.Usuario;
import model.Transaccion;

public class MenuHistorial implements ITransaccion {
    private Usuario usuario;

    public MenuHistorial(Usuario usuario) {

        this.usuario = usuario;
    }

    @Override
    public void ejecutar() {
        System.out.println("\n--- Historial de Transacciones ---");
        if (usuario.getHistorial().isEmpty()) {
            System.out.println("No hay transacciones registradas.");
        } else {
            for (Transaccion transaccion : usuario.getHistorial()) {
                System.out.println(transaccion);
            }
        }
    }
}
