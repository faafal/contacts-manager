package util;

import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.function.Predicate;

public class IoHandler {

  private final Scanner scanner;

  public IoHandler(Scanner scanner) {
    this.scanner = scanner;
  }

  public String readLine(String message) {
    System.out.print(message);
    return scanner.nextLine();
  }

  public void writeLine(String message) {
    if (message != null && !message.isEmpty()) {
      System.out.println(message);
    }
  }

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

  public LocalDateTime readDateTime(String message, String error) {
    try {
      return LocalDateTime.parse(readLine(message));
    } catch (Exception e) {
      writeLine(error);
      return null;
    }
  }

  public <T extends Enum<T>> T readEnum(String message, Class<T> enumType, String error) {
    try {
      return Enum.valueOf(enumType, readLine(message).toUpperCase());
    } catch (IllegalArgumentException e) {
      writeLine(error);
      return null;
    }
  }
}