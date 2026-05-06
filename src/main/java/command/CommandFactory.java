package command;

public final class CommandFactory {
  private CommandFactory() {
  }

  public static Command create(String input) {
    return CommandType.fromLabel(input).createCommand();
  }
}