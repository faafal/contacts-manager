package util;

import entities.Gender;
import java.time.LocalDateTime;
import java.util.function.Consumer;

/**
 * Helper class for checking if data is correct.
 */
public class Validator {

  private static final String REGEX =
      "^\\+?(?:\\([a-zA-Z0-9]+\\)|[a-zA-Z0-9]+(?:[ -]"
          + "\\([a-zA-Z0-9]{2,}\\))?)(?:[ -][a-zA-Z0-9]{2,})*$";

  /**
   * Checks if a phone number matches the required format.
   *
   * @param parsedPhoneNumber The phone number string to check.
   * @return True if valid, false otherwise.
   */
  public static boolean validatePhoneNumber(final String parsedPhoneNumber) {
    return parsedPhoneNumber.matches(REGEX);
  }

  /**
   * Helper to parse date strings.
   *
   * @param val Input string.
   * @param errorLogger Logger for errors.
   * @return Parsed date or null.
   */
  public static LocalDateTime parseDateTime(String val, Consumer<String> errorLogger) {
    try {
      return LocalDateTime.parse(val);
    } catch (Exception e) {
      errorLogger.accept("Bad birth date!");
      return null;
    }
  }

  /**
   * Helper to parse gender strings.
   *
   * @param val Input string.
   * @param errorLogger Logger for errors.
   * @return Parsed gender or null.
   */
  public static Gender parseGender(String val, Consumer<String> errorLogger) {
    try {
      return Gender.valueOf(val.toUpperCase());
    } catch (IllegalArgumentException e) {
      errorLogger.accept("Bad gender!");
      return null;
    }
  }
}
