package entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.function.Consumer;
import util.Validator;

/**
 * Base class for all types of contacts.
 */
public abstract class Contact implements Serializable {

  /**
   * Value representing empty {@link String}.
   */
  private static final String EMPTY_PHONE_NUMBER = "";
  private final LocalDateTime creationDate;
  protected String phoneNumber;
  private LocalDateTime lastEditDate;

  /**
   * Base constructor for a contact.
   *
   * @param phoneNumber The phone number.
   */
  public Contact(String phoneNumber) throws IllegalArgumentException {
    setPhoneNumber(phoneNumber);
    this.creationDate = LocalDateTime.now();
    this.lastEditDate = this.creationDate;
  }

  /**
   * Constructs a contact with existing creation and edit timestamps.
   *
   * @param phoneNumber The phone number.
   * @param creationDateTime When the contact was created.
   * @param lastEditDateTime When the contact was last edited.
   */
  public Contact(
      String phoneNumber,
      LocalDateTime creationDateTime,
      LocalDateTime lastEditDateTime
  ) throws IllegalArgumentException {
    setPhoneNumber(phoneNumber);
    this.creationDate = creationDateTime;
    this.lastEditDate = lastEditDateTime;
  }

  /**
   * Returns date when the contact was created.
   *
   * @return When the contact was created.
   * */
  public LocalDateTime getCreationDate() {
    return creationDate;
  }

  /**
   * Returns when the contact was last changed.
   *
   *  @return The last edit timestamp.
   */
  public LocalDateTime getLastEditDate() {
    return lastEditDate;
  }

  /**
   * Sets the last edit time to now.
   */
  protected void updateEditDate() {
    this.lastEditDate = LocalDateTime.now();
  }

  /**
   * Returns a map of fields that can be edited.
   *
   * @return A map of fields that can be edited.
   */
  public abstract Map<String, Consumer<String>> getEditableFields();

  /**
   * Returns the name of the contact.
   *
   * @return The name string.
   */
  public abstract String getName();

  /**
   * Returns {@link String} containing all fields
   * in String form allowing to easily search phrases.
   *
   * @return {@link String} containing all fields in String form.
   */
  public abstract String getSearchableString();

  public String getPhoneNumber() {
    return this.phoneNumber;
  }

  /**
   * Sets the phone number if it is valid.
   *
   * @param phoneNumber The number to set.
   */
  protected void setPhoneNumber(final String phoneNumber) {
    this.phoneNumber = Validator.validatePhoneNumber(phoneNumber)
        ? phoneNumber : EMPTY_PHONE_NUMBER;
  }

}
