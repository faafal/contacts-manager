package entities;

import java.io.Serializable;

public class Person extends Contact implements Serializable {
  private String firstName;
  private String lastName;
  private Gender gender;

  public Person(
      final String parsedPhoneNumber,
      final String parsedFirstName,
      final String parsedLastName,
      final Gender parsedGender
  ) {
    super(parsedPhoneNumber);
    this.firstName = parsedFirstName;
    this.lastName = parsedLastName;
    this.gender = parsedGender;
  }

  @Override
  public String getFields() {
    return "";
  }
}
