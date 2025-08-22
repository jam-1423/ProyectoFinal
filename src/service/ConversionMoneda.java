package service;

public class ConversionMoneda {

    public static double convertirASoles(double monto, String moneda) {
        switch (moneda.toUpperCase()) {
            case "USD":
                return monto * 3.4;
            case "EUR":
                return monto * 3.9;
            case "MXN":
                return monto * 0.18;
            case "PEN":
            default:
                return monto;
        }
    }
}
