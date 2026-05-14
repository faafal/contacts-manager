package command;

public final class ExitCommand implements Command {

  private final Runnable shutdownAction;

  public ExitCommand(Runnable shutdownAction) {
    this.shutdownAction = shutdownAction;
  }

  @Override
  public String execute() {
    shutdownAction.run();
    return "";
  }
}