import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Paciente> lista = new ArrayList<>();
        int opc;

        do {
            System.out.println("""
                MENU
                1. Registrar paciente particular
                2. Registrar paciente EPS
                3. Registrar paciente VIP
                4. Buscar paciente por documento
                5. Mostrar todos los pacientes
                6. Mostrar pacientes por tipo
                7. Calcular costo de consulta
                8. Mostrar consultas costosas
                9. Mostrar paciente que más pagó
                10. Salir
            """);

            opc = teclado.nextInt();

            switch (opc) {

                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = teclado.next();
                    System.out.print("Documento: ");
                    int doc = teclado.nextInt();
                    System.out.print("Costo: ");
                    double costo = teclado.nextDouble();

                    lista.add(new PacienteParticular(nombre, doc, costo));
                }

                case 2 -> {
                    System.out.print("Nombre: ");
                    String nombre = teclado.next();
                    System.out.print("Documento: ");
                    int doc = teclado.nextInt();
                    System.out.print("Costo: ");
                    double costo = teclado.nextDouble();
                    System.out.print("EPS: ");
                    String eps = teclado.next();

                    lista.add(new PacienteEPS(nombre, doc, costo, eps));
                }

                case 3 -> {
                    System.out.print("Nombre: ");
                    String nombre = teclado.next();
                    System.out.print("Documento: ");
                    int doc = teclado.nextInt();
                    System.out.print("Costo: ");
                    double costo = teclado.nextDouble();
                    System.out.print("Años fidelidad: ");
                    int anios = teclado.nextInt();

                    lista.add(new PacienteVIP(nombre, doc, costo, anios));
                }

                case 4 -> {
                    System.out.print("Documento: ");
                    int doc = teclado.nextInt();

                    boolean encontrado = false;

                    for (Paciente p : lista) {
                        if (p.getDocumento() == doc) {
                            p.mostrarDatos(p.calcularCostoFinal());
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Paciente no encontrado");
                    }
                }

                case 5 -> {
                    for (Paciente p : lista) {
                        p.mostrarDatos(p.calcularCostoFinal());
                    }
                }

                case 6 -> {
                    System.out.println("""
                        1. Particular
                        2. EPS
                        3. VIP
                    """);

                    int tipo = teclado.nextInt();

                    for (Paciente p : lista) {

                        if (tipo == 1 && p instanceof PacienteParticular) {
                            p.mostrarDatos(p.calcularCostoFinal());
                        }
                        else if (tipo == 2 && p instanceof PacienteEPS) {
                            p.mostrarDatos(p.calcularCostoFinal());
                        }
                        else if (tipo == 3 && p instanceof PacienteVIP) {
                            p.mostrarDatos(p.calcularCostoFinal());
                        }
                    }
                }

                case 7 -> {
                    System.out.print("Documento: ");
                    int doc = teclado.nextInt();

                    for (Paciente p : lista) {
                        if (p.getDocumento() == doc) {
                            System.out.println("Costo final: " + p.calcularCostoFinal());
                        }
                    }
                }

                case 8 -> {
                    for (Paciente p : lista) {
                        if (p.esConsultaCostosa()) {
                            p.mostrarDatos(p.calcularCostoFinal());
                        }
                    }
                }

                case 9 -> {
                    Paciente mayor = null;
                    double max = 0;

                    for (Paciente p : lista) {
                        double total = p.calcularCostoFinal();

                        if (total > max) {
                            max = total;
                            mayor = p;
                        }
                    }

                    if (mayor != null) {
                        System.out.println("\nPaciente que más pagó:");
                        mayor.mostrarDatos(max);
                    }
                }

                case 10 -> System.out.println("Saliendo...");
            }

        } while (opc != 10);
    }
}