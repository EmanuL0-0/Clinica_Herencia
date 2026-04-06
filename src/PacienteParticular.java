public class PacienteParticular extends Paciente {

    public PacienteParticular(String nombre, int documento, double costoConsulta) {
        super(nombre, documento, costoConsulta);
    }

    @Override
    public double calcularCostoFinal() {

        if (costoConsulta >= 400000) {
            return aplicarDescuento(0.15);
        } else if (costoConsulta >= 200000) {
            return aplicarDescuento(0.10);
        } else if (costoConsulta <= 50000) {
            return aplicarRecargo(0.05);
        }

        return costoConsulta;
    }
}