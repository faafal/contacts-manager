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
    return "";
  }
}
