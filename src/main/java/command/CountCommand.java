package command;

import engine.ContactsEngine;
import java.util.function.Supplier;

/**
 * Handles the logic for a specific menu action.
 */
public final class CountCommand implements Command {

  private final Supplier<Integer> countProvider;

  /**
   * Creates a {@link Command} which when executed
   * returns message with number of records.
   *
   * @param countProvider {@link FunctionalInterface} invoking
   *                      {@link ContactsEngine#getNumberOfContacts()}
   */
  public CountCommand(Supplier<Integer> countProvider) {
    this.countProvider = countProvider;
  }

  /**
   * Shows how many records are in the book.
   *
   * @return A string with the total count of records.
   */
  @Override
  public String execute() {
    int count = countProvider.get();
    return "The Phone Book has " + count + " record" + (count == 1 ? "." : "s.");
  }
}