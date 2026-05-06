package command;

import java.util.Arrays;
import java.util.function.Supplier;

public enum CommandType {
  ADD("add", AddCommand::new),
  LIST("list", ListCommand::new),
  SEARCH("search", SearchCommand::new),
  COUNT("count", CountCommand::new),
  EXIT("exit", ExitCommand::new),
  UNKNOWN("", UnknownCommand::new);

  private final String label;
  private final Supplier<Command> constructor;

  CommandType(String label, Supplier<Command> constructor) {
    this.label = label;
    this.constructor = constructor;
  }

  public static CommandType fromLabel(String text) {
    String cleanedInput = text == null ? "" : text.trim().toLowerCase();

    return Arrays.stream(values())
        .filter(type -> !type.label.isEmpty() && type.label.equals(cleanedInput))
        .findFirst()
        .orElse(UNKNOWN);
  }

  public Command createCommand() {
    return constructor.get();
  }

  @Override
  public String toString() {
    return label;
  }
}