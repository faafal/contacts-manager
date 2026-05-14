package util;

import entities.Gender;
import java.time.LocalDateTime;
import java.util.function.Consumer;

public class Validator {

  private static final String REGEX =
      "^\\+?(?:\\([a-zA-Z0-9]+\\)|[a-zA-Z0-9]+(?:[ -]"
          + "\\([a-zA-Z0-9]{2,}\\))?)(?:[ -][a-zA-Z0-9]{2,})*$";

  public static boolean validatePhoneNumber(final String parsedPhoneNumber) {
    return parsedPhoneNumber.matches(REGEX);
  }

  public static LocalDateTime parseDateTime(String val, Consumer<String> errorLogger) {
    try {
      return LocalDateTime.parse(val);
    } catch (Exception e) {
      errorLogger.accept("Bad birth date!");
      return null;
    }
  }

  public static Gender parseGender(String val, Consumer<String> errorLogger) {
    try {
      return Gender.valueOf(val.toUpperCase());
    } catch (IllegalArgumentException e) {
      errorLogger.accept("Bad gender!");
      return null;
    }
  }
}
