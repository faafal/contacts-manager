package entities;

import java.time.LocalDateTime;

public record OrgProxy(
    String organizationName,
    String address,
    String phoneNumber,
    LocalDateTime created,
    LocalDateTime edited
) implements ContactProxy {

}
