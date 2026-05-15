package util;

import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.function.Predicate;

/**
 * Manages reading from and writing to the terminal.
 */
public class IoHandler {

  private final Scanner scanner;

  /**
   * Creates a handler for writing and taking input.
   *
   * @param scanner The scanner to use for input.
   */
  public IoHandler(Scanner scanner) {
    this.scanner = scanner;
  }

  /**
   * Prints a message and reads the user's input line.
   *
   * @param message The message to show the user.
   * @return The text typed by the user.
   */
  public String readLine(String message) {
    System.out.print(message);
    return scanner.nextLine();
  }

  /**
   * Writes parsed message into terminal.
   *
   * @param message message to print.
   */
  public void writeLine(String message) {
    if (message != null && !message.isEmpty()) {
      System.out.println(message);
    }
  }

  /**
   * Asks for input repeatedly until the validator says it is okay.
   *
   * @param message The message to show.
   * @param validator The rule to check the input.
   * @param error The message to show if the input is wrong.
   * @return The first valid input received.
   */
  public String askUntilValid(
      String message,
      Predicate<String> validator,
      String error
  ) {
    while (true) {
      String input = readLine(message);
      if (validator.test(input)) {
        return input;
      }
      writeLine(error);
    }
  }

  /**
   * Reads a date from user input.
   *
   * @param message Prompt message.
   * @param error Error message.
   * @return Parsed date or null.
   */
  public LocalDateTime readDateTime(String message, String error) {
    try {
      return LocalDateTime.parse(readLine(message));
    } catch (Exception e) {
      writeLine(error);
      return null;
    }
  }

  /**
   * Reads an enum value from user input.
   *
   * @param message Prompt message.
   * @param enumType The enum class.
   * @param error Error message.
   * @return Parsed enum or null.
   */
  public <T extends Enum<T>> T readEnum(String message, Class<T> enumType, String error) {
    try {
      return Enum.valueOf(enumType, readLine(message).toUpperCase());
    } catch (IllegalArgumentException e) {
      writeLine(error);
      return null;
    }
  }
}