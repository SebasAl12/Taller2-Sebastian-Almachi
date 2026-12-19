package src;

public class Main {
	public static void main(String[] args) {
		
        MetodoPago[] metodos = new MetodoPago[2];
        metodos[0] = new TarjetadeCredito("Ana López", 150.0, 700.0);
        metodos[1] = new TransferenciaBancaria("Carlos Ruiz", 200.0);

        for (int i = 0; i < metodos.length; i++) {
            metodos[i].procesarPago(150.0);
        }

        metodos[0].procesarPago(100.0, "EUR");

        for (int i = 0; i < metodos.length; i++) {
            if (metodos[i] instanceof Reembolsable) {
                Reembolsable r = (Reembolsable) metodos[i];
                r.mostrarPoliticaReembolso();
                r.reembolsar(50.0);
            } else {
                System.out.println("[" + metodos[i].idAuditoria + "] No admite reembolsos.");
      }
     }
  }
}


