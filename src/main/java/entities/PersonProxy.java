package entities;

import java.time.LocalDateTime;

/**
 * Data record for a person.
 *
 * @param firstName person first name.
 * @param lastName person last name.
 * @param phoneNumber person contact number.
 * @param birthDate person birthdate.
 * @param gender person gender.
 * @param created person contact creation date.
 * @param edited person contact last edit date.
 */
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
