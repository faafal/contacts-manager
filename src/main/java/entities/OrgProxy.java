package entities;

import java.time.LocalDateTime;

/**
 * Data record for an organization.
 *
 * @param organizationName organization name.
 * @param address organization address.
 * @param phoneNumber organization contact number.
 * @param created organization contact creation date.
 * @param edited organization contact last edit date.
 */
public record OrgProxy(
    String organizationName,
    String address,
    String phoneNumber,
    LocalDateTime created,
    LocalDateTime edited
) implements ContactProxy {

}
