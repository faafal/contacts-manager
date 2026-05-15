package command;

import engine.ContactsEngine;
import entities.Contact;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.IntStream;

/**
 * Handles the logic for a specific menu action.
 */
public final class ListCommand implements Command {

  private final Supplier<List<Contact>> contactProvider;

  /**
   * Creates a {@link Command} which when executed
   * lists contact list.
   *
   * @param contactProvider {@link FunctionalInterface} invoking
   *                        {@link ContactsEngine#getContactList()}.
   */
  public ListCommand(Supplier<List<Contact>> contactProvider) {
    this.contactProvider = contactProvider;
  }

  /**
   * Shows all contacts in a list.
   *
   * @return A formatted string listing all current contacts.
   */
  @Override
  public String execute() {
    List<Contact> contacts = contactProvider.get();
    StringBuilder builder = new StringBuilder();
    IntStream.range(0, contacts.size()).forEach(i -> {
      builder.append(i + 1);
      builder.append(". ");
      builder.append(contacts.get(i).getName());
      builder.append("\n");
    });
    return builder.toString();
  }
}