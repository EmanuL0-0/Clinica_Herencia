public class PacienteVIP extends Paciente {

    private int aniosFidelidad;

    public PacienteVIP(String nombre, int documento, double costoConsulta, int aniosFidelidad) {
        super(nombre, documento, costoConsulta);
        this.aniosFidelidad = aniosFidelidad;
    }

    @Override
    public double calcularCostoFinal() {

        double total;

        if (aniosFidelidad >= 10) {
            total = aplicarDescuento(0.40);
        } else if (aniosFidelidad >= 5) {
            total = aplicarDescuento(0.30);
        } else {
            total = aplicarDescuento(0.20);
        }

        if (total > 300000) {
            total = 300000;
        }

        return total;
    }
}