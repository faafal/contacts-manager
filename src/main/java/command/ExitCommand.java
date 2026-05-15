package command;

import entities.Contact;

/**
 * Handles the logic for a specific menu action.
 */
public final class ExitCommand implements Command {

  private final Runnable shutdownAction;

  /**
   * Creates a {@link Command} which when executed closes the application.
   *
   * @param shutdownAction {@link Runnable} invoking the system exit logic.
   */
  public ExitCommand(Runnable shutdownAction) {
    this.shutdownAction = shutdownAction;
  }

  /**
   * Closes the application.
   */
  @Override
  public String execute() {
    shutdownAction.run();
    return "";
  }
}