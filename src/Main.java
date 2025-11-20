import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        LocalDate fecha1 = null;
        LocalDate fecha2 = null;
        try {
            if (fecha1 != null && fecha2 != null & fecha1.isAfter(fecha2)) {
                throw new IllegalArgumentException("La fecha1 no puede ser posterior a la fecha2");
            }
            List<entities> vuelosLista = utils.vuelos.stream()
                    .filter(f -> fecha1 == null || f.getFechaSalida().isAfter(fecha1))
                    .filter(f -> fecha2 == null || f.getFechaSalida().isBefore(fecha2))
                    .sorted(Comparator.comparing(entities::getFechaSalida))
                    .toList();

            vuelosLista.forEach(System.out::println);

        } catch (IllegalArgumentException e) {
            System.out.println("Error en las fechas introducidas: " + e.getMessage());
        }
    }
}