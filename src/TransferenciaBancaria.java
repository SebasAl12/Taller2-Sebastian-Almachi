package src;

public class TransferenciaBancaria extends MetodoPago {

	private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String titular, double saldoDisponible) {
        super(titular, saldoDisponible);
    }

    @Override
    public boolean procesarPago(double monto) {
        double total = monto + COMISION_FIJA;
        if (monto <= 0 || saldoDisponible < total) {
            System.out.println("[" + idAuditoria + "] Transferencia rechazada.");
            return false;
        }
        saldoDisponible -= total;
        System.out.println("[" + idAuditoria + "] Transferencia aprobada (comisión 1.50). Saldo: " + saldoDisponible);
        return true;
    }
}