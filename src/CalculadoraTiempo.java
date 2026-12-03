public class CalculadoraTiempo {

    // Carlos Guerra: feature/horas-a-minutos
    public int convertirHorasAMinutos(int horas) {
    return horas * 60;
}

    // Brayan Ibaez: feature/minutos-a-segundos - mejora: soporta decimales
    public double convertirMinutosASegundos(double minutos) {
        return minutos * 60;
    }

    // Isacc Jaraba: feature/dias-a-horas
    public int convertirDiasAHoras(int dias) {
        // TODO: implementar
        return 0;
    }

    // Sayi Perez: feature/sumar-minutos
    // Recibe la hora inicial en formato "HH:mm" y retorna la nueva hora en "HH:mm"
    public String sumarMinutosAHora(String horaInicial, int minutosASumar) {
        // TODO: implementar
        return "";
    }
}
