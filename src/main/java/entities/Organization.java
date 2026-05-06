package entities;

import java.io.Serializable;

public class Organization extends Contact implements Serializable {
  private String organizationName;
  private String address;

  public Organization(
      final String parsedPhoneNumber,
      final String parsedOrganizationName,
      final String parsedAddress
  ) {
    super(parsedPhoneNumber);
    this.organizationName = parsedOrganizationName;
    this.address = parsedAddress;
  }

  @Override
  public String getFields() {
    return "name, address, number";
  }

  @Override
  public void modifyField(String field, String value) {
    switch (field) {
      case "number" -> this.setPhoneNumber(value);
      case "name" -> this.organizationName = value;
      case "address" -> this.address = value;
      default -> throw new IllegalArgumentException();
    }
  }
}
