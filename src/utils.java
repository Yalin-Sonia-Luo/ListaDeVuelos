import java.time.LocalDate;
import java.util.List;

public class utils {
    public static final List<entities> vuelos = List.of(
            new entities("AX47291", "Qatar airways", "Madrid", "Doha", LocalDate.of(2025, 12, 6 ), LocalDate.of(2025,12,7)),
            new entities("QJ903158", "Iberia", "Valencia", "Mallorca", LocalDate.of(2026, 2, 16 ), LocalDate.of(2026, 2, 16 )),
            new entities("LT225904", "ANA All Nippon Airways", "Roma", "Japon", LocalDate.of(2025, 12, 19 ), LocalDate.of(2025,12,20)),
            new entities("BR781036", "Hainan Airlines", "EEUU", "Xi'an", LocalDate.of(2026, 5, 22 ), LocalDate.of(2026, 5, 23 )),
            new entities("XM549827", "Ryanair", "Madrid", "Mexico", LocalDate.of(2026, 8, 25 ), LocalDate.of(2026, 8, 26)),
            new entities("FV112945", "Iberia", "Barcelona", "Lanzarote", LocalDate.of(2025, 6, 13 ), LocalDate.of(2025, 6, 13 )),
            new entities("CP760331", "Ryanair", "Madrid", "Fuerteventura", LocalDate.of(2027, 7, 6 ), LocalDate.of(2027, 7, 6)),
            new entities("ZN308492", "Avianca", "Bogotá", "Lima", LocalDate.of(2026, 11, 20 ), LocalDate.of(2026, 11, 20 )),
            new entities("HK992570", "Gol Linhas Aéreas", "São Paulo", "Río de Janeiro", LocalDate.of(2026, 1, 9 ), LocalDate.of(2026, 1, 10)),
            new entities("TR614782", "Air Canada", "Toronto", "Chicago", LocalDate.of(2025, 12, 12 ), LocalDate.of(2025,12,12))

    );

}
