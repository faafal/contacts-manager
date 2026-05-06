package entities;

import java.io.Serializable;
import java.time.LocalDate;

public class Person extends Contact implements Serializable {
  private String firstName;
  private String lastName;
  private LocalDate birthDate;
  private Gender gender;

  public Person(
      final String parsedPhoneNumber,
      final String parsedFirstName,
      final String parsedLastName,
      final LocalDate parsedBirthDate,
      final Gender parsedGender
  ) {
    super(parsedPhoneNumber);
    this.firstName = parsedFirstName;
    this.lastName = parsedLastName;
    this.birthDate = parsedBirthDate;
    this.gender = parsedGender;
  }

  @Override
  public String getFields() {
    return "name, surname, birth, gender, number";
  }

  @Override
  public void modifyField(String field, String value) {
    switch (field) {
      case "number" -> this.setPhoneNumber(value);
      case "name" -> this.firstName = value;
      case "surname" -> this.lastName = value;
      case "gender" -> gender = switch (value) {
        case "male", "m" -> Gender.M;
        case "female", "f" -> Gender.F;
        default -> throw new IllegalArgumentException();
      };
      default -> throw new IllegalArgumentException();
    }
  }
}
