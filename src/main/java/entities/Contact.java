package entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.function.Consumer;
import util.Validator;

public abstract class Contact implements Serializable {


  private static final String EMPTY_PHONE_NUMBER = "";
  private final LocalDateTime creationDate;
  protected String phoneNumber;
  private LocalDateTime lastEditDate;

  public Contact(String phoneNumber) throws IllegalArgumentException {
    setPhoneNumber(phoneNumber);
    this.creationDate = LocalDateTime.now();
    this.lastEditDate = this.creationDate;
  }

  public LocalDateTime getCreationDate() {
    return creationDate;
  }

  public LocalDateTime getLastEditDate() {
    return lastEditDate;
  }

  protected void updateEditDate() {
    this.lastEditDate = LocalDateTime.now();
  }

  public abstract Map<String, Consumer<String>> getEditableFields();

  public abstract String getName();

  public abstract String getSearchableString();

  public String getPhoneNumber() {
    return this.phoneNumber;
  }

  protected void setPhoneNumber(final String phoneNumber) {
    this.phoneNumber = Validator.validatePhoneNumber(phoneNumber)
        ? phoneNumber : EMPTY_PHONE_NUMBER;
  }

}
