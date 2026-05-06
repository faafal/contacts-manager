package entities;

import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class Contact implements Serializable {

  private String phoneNumber;
  private final LocalDateTime creationDate;
  private LocalDateTime lastEditDate;
  private static final String REGEX =
      "^\\+?(?:\\([a-zA-Z0-9]+\\)|[a-zA-Z0-9]+(?:[ -]"
      + "\\([a-zA-Z0-9]{2,}\\))?)(?:[ -][a-zA-Z0-9]{2,})*$";
  private static final String EMPTY_PHONE_NUMBER = "";

  public Contact(String phoneNumber) throws IllegalArgumentException {
    this.phoneNumber = validatePhoneNumber(phoneNumber)?
        phoneNumber : EMPTY_PHONE_NUMBER;
    this.creationDate = LocalDateTime.now();
    this.lastEditDate = this.creationDate;
  }

  public abstract String getFields();

  private boolean validatePhoneNumber(final String parsedPhoneNumber) {
    return parsedPhoneNumber.matches(REGEX);
  }

  public String getPhoneNumber() {
    return this.phoneNumber;
  }

}
