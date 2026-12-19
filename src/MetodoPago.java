package src;

import java.util.Random;

public abstract class MetodoPago {

	
	protected final String idAuditoria;
    protected String titular;
    protected double saldoDisponible;

  
    static class RegistroAuditoria {
        static int totalMetodosCreados;
        private static final String CARACTERES = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        private static final Random ALEATORIO = new Random();

        static {
            totalMetodosCreados = 0;
            System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
        }

        static String registrarNuevaInstancia() {
            String codigo = "";
            for (int i = 0; i < 8; i++) {
                codigo = codigo + CARACTERES.charAt(ALEATORIO.nextInt(CARACTERES.length()));
            }
            totalMetodosCreados = totalMetodosCreados + 1;
            String id = "AUD-" + codigo;
            System.out.println("[TRAZABILIDAD] Instancia #" + totalMetodosCreados + " con ID: " + id);
            return id;
        }
    }

    {
        this.idAuditoria = RegistroAuditoria.registrarNuevaInstancia();
    }

    public MetodoPago(String titular, double saldoDisponible) {
        this.titular = titular;
        this.saldoDisponible = saldoDisponible;
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {
        if (monto <= 0) {
            System.out.println("[" + idAuditoria + "] Monto inválido.");
            return false;
        }

        String divisa = (moneda == null) ? "USD" : moneda.toUpperCase();
        double tasa = 1.0;

        if (divisa.equals("EUR")) {
            tasa = 1.10;
        } else if (divisa.equals("MXN")) {
            tasa = 0.055;
        } else {
            divisa = "USD";
        }

        double montoUsd = monto * tasa;
        System.out.println("[" + idAuditoria + "] Conversión " + divisa + " -> USD: " + monto + " * " + tasa + " = " + montoUsd);
        return procesarPago(montoUsd);
    }
}
	