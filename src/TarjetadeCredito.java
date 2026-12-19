package src;

public class TarjetadeCredito extends MetodoPago implements Reembolsable {

	private double limiteCredito;

    public TarjetadeCredito(String titular, double saldoDisponible, double limiteCredito) {
        super(titular, saldoDisponible);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0 || monto > (saldoDisponible + limiteCredito)) {
            System.out.println("[" + idAuditoria + "] Cargo TC rechazado.");
            return false;
        }
        saldoDisponible -= monto;
        System.out.println("[" + idAuditoria + "] Cargo TC aprobado. Saldo: " + saldoDisponible);
        return true;
    }

    @Override
    public boolean reembolsar(double monto) {
        if (monto <= 0) {
            return false;
        }
        saldoDisponible += monto;
        System.out.println("[" + idAuditoria + "] Reembolso TC: +" + monto + ". Saldo: " + saldoDisponible);
        return true;
    }
}