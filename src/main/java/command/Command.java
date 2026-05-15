package command;

import java.io.IOException;

/**
 * Interface for application commands.
 */
public interface Command {

  /**
   * Executes the command logic.
   *
   * @return Success or status message.
   * @throws IOException If execution fails.
   */
  String execute() throws IOException;
}