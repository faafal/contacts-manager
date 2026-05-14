package command;

import java.util.function.Supplier;

public final class CountCommand implements Command {

  private final Supplier<Integer> countProvider;

  public CountCommand(Supplier<Integer> countProvider) {
    this.countProvider = countProvider;
  }

  @Override
  public String execute() {
    int count = countProvider.get();
    return "The Phone Book has " + count + " record" + (count == 1 ? "." : "s.");
  }
}