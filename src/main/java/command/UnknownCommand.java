package command;

/**
 * Handles the logic for a specific menu action.
 */
public final class UnknownCommand implements Command {

  /**
   * Returns message.
   *
   * @return {@link String} message.
   */
  @Override
  public String execute() {
    return "Unknown Command!";
  }
}