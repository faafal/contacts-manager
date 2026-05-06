package command;

import java.io.IOException;

public class UnknownCommand implements Command {
  @Override
  public String execute() throws IOException {
    return "Unknown CommandType";
  }
}
