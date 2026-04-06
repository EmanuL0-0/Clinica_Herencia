public class PacienteEPS extends Paciente {

    private String nombreEPS;

    public PacienteEPS(String nombre, int documento, double costoConsulta, String nombreEPS) {
        super(nombre, documento, costoConsulta);
        this.nombreEPS = nombreEPS;
    }

    @Override
    public double calcularCostoFinal() {

        double porcentaje;

        if (costoConsulta >= 300000) {
            porcentaje = 0.25;
        } else if (costoConsulta >= 80000) {
            porcentaje = 0.20;
        } else {
            porcentaje = 0.30;
        }

        double copago = costoConsulta * porcentaje;

        if (esConsultaCostosa()) {
            copago = copago - (copago * 0.05);
        }

        return copago;
    }
}