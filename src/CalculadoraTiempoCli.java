import java.util.Scanner;

public class CalculadoraTiempoCli {

    private final CalculadoraTiempo calculadora = new CalculadoraTiempo();
    private final Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = Integer.parseInt(scanner.nextLine().trim());
            switch (opcion) {
                case 1 -> horasAMinutos();
                case 2 -> minutosASegundos();
                case 3 -> diasAHoras();
                case 4 -> sumarMinutos();
                case 5 -> System.out.println("Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    private void mostrarMenu() {
        System.out.println("\n=== Calculadora de Tiempo ===");
        System.out.println("1. Convertir horas a minutos");
        System.out.println("2. Convertir minutos a segundos");
        System.out.println("3. Convertir días a horas");
        System.out.println("4. Sumar minutos a una hora");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void horasAMinutos() {
        System.out.print("Ingrese la cantidad de horas: ");
        double horas = Double.parseDouble(scanner.nextLine().trim());
        System.out.println(horas + " horas equivalen a "
                + calculadora.convertirHorasAMinutos((int) horas) + " minutos.");
    }

    private void minutosASegundos() {
        System.out.print("Ingrese la cantidad de minutos: ");
        double minutos = Double.parseDouble(scanner.nextLine().trim());

        if (minutos == 0) {
            System.out.println("No se puede convertir 0 minutos.");
            return;
        }

        if (minutos < 0) {
            System.out.println("No se pueden convertir minutos negativos.");
            return;
        }

        System.out.println(minutos + " minutos equivalen a "
                + calculadora.convertirMinutosASegundos(minutos) + " segundos.");
    }

    private void diasAHoras() {
        System.out.print("Ingrese la cantidad de días: ");
        double dias = Double.parseDouble(scanner.nextLine().trim());
        System.out.println(dias + " días equivalen a "
                + calculadora.convertirDiasAHoras((int) dias) + " horas.");
    }

    private void sumarMinutos() {
        System.out.print("Ingrese la hora inicial (HH:mm): ");
        String hora = scanner.nextLine().trim();
        System.out.print("Ingrese los minutos a sumar: ");
        int minutos = Integer.parseInt(scanner.nextLine().trim());
        System.out.println("La nueva hora es: "
                + calculadora.sumarMinutosAHora(hora, minutos));
    }
}
