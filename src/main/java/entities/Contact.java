package entities;

import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class Contact implements Serializable {

  private String phoneNumber;
  private final LocalDateTime creationDate;
  private LocalDateTime lastEditDate;
  private static final String REGEX = "^\\+?(\\(?[a-zA-Z0-9]+\\)?([\\s-]?))+$";

  public Contact(String phoneNumber) {
    this.phoneNumber = phoneNumber;
    this.creationDate = LocalDateTime.now();
    this.lastEditDate = this.creationDate;
  }

  public abstract String getFields();

  public boolean setPhoneNumber(final String parsedPhoneNumber) {
    if(validatePhoneNumber(parsedPhoneNumber)) {
      this.phoneNumber = parsedPhoneNumber;
      return true;
    }else{
      return false;
    }
  }

  private boolean validatePhoneNumber(final String parsedPhoneNumber) {
    return parsedPhoneNumber.matches(REGEX);
  }

}
