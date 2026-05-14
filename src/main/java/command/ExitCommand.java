package command;

import entities.Contact;

/**
 * Handles the logic for a specific menu action.
 */
public final class ExitCommand implements Command {

  private final Runnable shutdownAction;

  /**
   * Creates a {@link Command} which when executed deletes contact from contact list.
   *
   * @param shutdownAction {@link FunctionalInterface} invoking
   *                       {@link engine.ContactsEngine#removeContact(Contact)}.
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