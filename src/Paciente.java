public class Paciente {

    protected String nombre;
    protected int documento;
    protected double costoConsulta;

    public Paciente(String nombre, int documento, double costoConsulta) {
        this.nombre = nombre;
        this.documento = documento;
        this.costoConsulta = costoConsulta;
    }

    public int getDocumento() {
        return documento;
    }

    public double calcularCostoFinal() {
        return costoConsulta;
    }

    public double aplicarDescuento(double porcentaje) {
        return costoConsulta - (costoConsulta * porcentaje);
    }

    public double aplicarRecargo(double porcentaje) {
        return costoConsulta + (costoConsulta * porcentaje);
    }

    public boolean esConsultaCostosa() {
        return costoConsulta > 300000;
    }

    public void mostrarDatos(double costoFinal) {
        System.out.println("\nPaciente:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Documento: " + documento);
        System.out.println("Costo base: " + costoConsulta);
        System.out.println("Costo final: " + costoFinal);
    }
}