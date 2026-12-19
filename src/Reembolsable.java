package src;

public interface Reembolsable {
	
	int DIAS_POLITICA_ESTANDAR = 30;

    boolean reembolsar(double monto);

    default void mostrarPoliticaReembolso() {
        System.out.println("Política estándar de reembolso: " + DIAS_POLITICA_ESTANDAR + " días calendario.");
    }
}
