package entities;

import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class Contact implements Serializable {

  private static final String REGEX =
      "^\\+?(?:\\([a-zA-Z0-9]+\\)|[a-zA-Z0-9]+(?:[ -]"
          + "\\([a-zA-Z0-9]{2,}\\))?)(?:[ -][a-zA-Z0-9]{2,})*$";
  private static final String EMPTY_PHONE_NUMBER = "";
  private final LocalDateTime creationDate;
  private String phoneNumber;
  private LocalDateTime lastEditDate;

  public Contact(String phoneNumber) throws IllegalArgumentException {
    setPhoneNumber(phoneNumber);
    this.creationDate = LocalDateTime.now();
    this.lastEditDate = this.creationDate;
  }

  public abstract String getFields();

  public abstract void modifyField(String field, String value);

  private boolean validatePhoneNumber(final String parsedPhoneNumber) {
    return parsedPhoneNumber.matches(REGEX);
  }

  public String getPhoneNumber() {
    return this.phoneNumber;
  }

  protected void setPhoneNumber(final String phoneNumber) {
    this.phoneNumber = validatePhoneNumber(phoneNumber)
        ? phoneNumber : EMPTY_PHONE_NUMBER;
  }

}
