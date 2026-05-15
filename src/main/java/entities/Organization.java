package entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Represents an organization contact.
 */
public class Organization extends Contact implements Serializable {

  private String organizationName;
  private String address;

  /**
   * Creates an instance with provided data.
   *
   * @param parsedPhoneNumber Contact number.
   * @param parsedOrganizationName organization name.
   * @param parsedAddress organization address.
   */
  public Organization(
      final String parsedPhoneNumber,
      final String parsedOrganizationName,
      final String parsedAddress
  ) {
    super(parsedPhoneNumber);
    this.organizationName = parsedOrganizationName;
    this.address = parsedAddress;
  }

  /**
   * Constructs an organization contact with full historical data.
   *
   * @param parsedPhoneNumber Contact number.
   * @param parsedOrganizationName organization name.
   * @param parsedAddress organization address.
   * @param creationDate When the contact was created.
   * @param lastEditDate When the contact was last edited.
   */
  public Organization(
      final String parsedPhoneNumber,
      final String parsedOrganizationName,
      final String parsedAddress,
      final LocalDateTime creationDate,
      final LocalDateTime lastEditDate
  ) {
    super(parsedPhoneNumber, creationDate, lastEditDate);
    this.organizationName = parsedOrganizationName;
    this.address = parsedAddress;
  }

  @Override
  public Map<String, Consumer<String>> getEditableFields() {
    return Map.of(
        "name", val -> {
          this.organizationName = val;
          updateEditDate();
        },
        "address", val -> {
          this.address = val;
          updateEditDate();
        },
        "number", val -> {
          this.setPhoneNumber(val);
          updateEditDate();
        }
    );
  }

  /**
   * Returns the organization name.
   *
   * @return The organization name.
   */
  public String getOrganizationName() {
    return organizationName;
  }

  /**
   * Returns the address of the organization.
   *
   * @return The address string.
   */
  public String getAddress() {
    return address;
  }

  @Override
  public String toString() {
    return "Organization name: " + organizationName + "\n"
        + "Address: " + address + "\n"
        + "Number: " + (phoneNumber.isEmpty() ? "[no number]" : phoneNumber) + "\n"
        + "Time created: " + getCreationDate() + "\n"
        + "Time last edit: " + getLastEditDate();
  }

  /**
   * Returns the name of the organization.
   *
   * @return The first name.
   */
  @Override
  public String getName() {
    return organizationName;
  }

  public String getSearchableString() {
    return organizationName + " " + address + " " + phoneNumber;
  }
}
