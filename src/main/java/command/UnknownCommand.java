package command;

public final class UnknownCommand implements Command {

  @Override
  public String execute() {
    return "Unknown Command!";
  }
}