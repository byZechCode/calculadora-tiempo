public class CalculadoraTiempo {

    // Carlos Guerra: feature/horas-a-minutos
    public int convertirHorasAMinutos(int horas) {
    return horas * 60;
}

    // Brayan Ibaez: feature/minutos-a-segundos - mejora: soporta decimales
    public double convertirMinutosASegundos(double minutos) {
        return minutos * 60;
    }

    // Isaac Jaraba: feature/dias-a-horas
    public int convertirDiasAHoras(int dias) {
    return dias * 24;
}

    // Sayi Perez: feature/sumar-minutos
    // Recibe la hora inicial en formato "HH:mm" y retorna la nueva hora en "HH:mm"
    public String sumarMinutosAHora(String horaInicial, int minutosASumar) {
    String[] partes = horaInicial.trim().split(":");
    int horas = Integer.parseInt(partes[0]);
    int minutos = Integer.parseInt(partes[1]);

    int minutosPorDia = 24 * 60;
    int total = horas * 60 + minutos + minutosASumar;
    total = ((total % minutosPorDia) + minutosPorDia) % minutosPorDia;

    return String.format("%02d:%02d", total / 60, total % 60);
}

}
