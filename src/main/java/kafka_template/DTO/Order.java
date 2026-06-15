package kafka_template.DTO;

public record Order(
        Long id,
        String product,
        Double price
) {}