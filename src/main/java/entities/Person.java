package entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import util.Validator;

/**
 * Represents a person contact.
 */
public class Person extends Contact implements Serializable {

  private String firstName;
  private String lastName;
  private LocalDateTime birthDate;
  private Gender gender;

  /**
   * Creates an instance with provided data.
   *
   * @param parsedPhoneNumber Contact number.
   * @param parsedFirstName person's name.
   * @param parsedLastName  person's last name.
   * @param parsedBirthDate person's birthdate.
   * @param parsedGender person's gender.
   */
  public Person(
      final String parsedPhoneNumber,
      final String parsedFirstName,
      final String parsedLastName,
      final LocalDateTime parsedBirthDate,
      final Gender parsedGender
  ) {
    super(parsedPhoneNumber);
    this.firstName = parsedFirstName;
    this.lastName = parsedLastName;
    this.birthDate = parsedBirthDate;
    this.gender = parsedGender;
  }

  /**
   * Constructs a person contact with full historical data.
   *
   * @param parsedPhoneNumber Contact number.
   * @param parsedFirstName person's name.
   * @param parsedLastName  person's last name.
   * @param parsedBirthDate person's birthdate.
   * @param creationDate When the contact was created.
   * @param lastEditDate When the contact was last edited.
   * @param parsedGender person's gender.
   */
  public Person(
      final String parsedPhoneNumber,
      final String parsedFirstName,
      final String parsedLastName,
      final LocalDateTime parsedBirthDate,
      final LocalDateTime creationDate,
      final LocalDateTime lastEditDate,
      final Gender parsedGender
  ) {
    super(parsedPhoneNumber, creationDate, lastEditDate);
    this.firstName = parsedFirstName;
    this.lastName = parsedLastName;
    this.birthDate = parsedBirthDate;
    this.gender = parsedGender;
  }

  /**
   * Returns the first name of the person.
   *
   * @return The first name.
   */
  @Override
  public String getName() {
    return firstName + " " + lastName;
  }

  @Override
  public Map<String, Consumer<String>> getEditableFields() {
    Map<String, Consumer<String>> fields = new HashMap<>();
    fields.put("name", val -> {
      this.firstName = val;
      updateEditDate();
    });
    fields.put("surname", val -> {
      this.lastName = val;
      updateEditDate();
    });
    fields.put("number", val -> {
      this.setPhoneNumber(val);
      updateEditDate();
    });
    fields.put("birth", val -> {
      this.birthDate = Validator.parseDateTime(val, System.out::println);
      updateEditDate();
    });
    fields.put("gender", val -> {
      Gender parsed = Validator.parseGender(val, System.out::println);
      if (parsed != null) {
        this.gender = parsed;
        updateEditDate();
      }
    });
    return fields;
  }

  /**
   * Returns the first name of the person.
   *
   * @return The first name.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Returns the last name of the person.
   *
   * @return The last name.
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * Returns the birthdate of the person.
   *
   * @return The birthdate or null if not specified.
   */
  public LocalDateTime getBirthDate() {
    return birthDate;
  }

  /**
   * Returns the gender of the person.
   *
   * @return The gender or null if not specified.
   */
  public Gender getGender() {
    return gender;
  }

  @Override
  public String toString() {
    return
        "Name: " + firstName + "\n"
            + "Surname: " + lastName + "\n"
            + "Birth date: " + (birthDate == null ? "[no data]" : birthDate) + "\n"
            + "Gender: " + (gender == null ? "[no data]" : gender) + "\n"
            + "Number: " + (phoneNumber.isEmpty() ? "[no data]" : phoneNumber) + "\n"
            + "Time created: " + super.getCreationDate() + "\n"
            + "Time last edit: " + super.getLastEditDate();
  }

  public String getSearchableString() {
    return firstName + " " + lastName + " " + (birthDate != null ? birthDate.toString() : "")
        + " " + (gender != null ? gender.toString() : "") + " " + phoneNumber;
  }
}
