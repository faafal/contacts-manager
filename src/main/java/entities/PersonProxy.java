package entities;

import java.time.LocalDateTime;

public record PersonProxy(
    String firstName,
    String lastName,
    String phoneNumber,
    LocalDateTime birthDate,
    Gender gender,
    LocalDateTime created,
    LocalDateTime edited
) implements ContactProxy {

}
