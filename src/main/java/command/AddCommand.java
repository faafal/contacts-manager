package command;

import entities.Contact;
import java.util.function.Consumer;
import java.util.function.Supplier;
import util.ContactPrompt;

/**
 * Handles the logic for a specific menu action.
 */
public final class AddCommand implements Command {

  private final Consumer<Contact> addAction;
  private final Supplier<Contact> contactBuilder;

  /**
   * Creates a {@link Command} which when executed
   * adds contact to contact list.
   *
   * @param addAction Functional interface adding record to contact list.
   * @param contactBuilder {@link FunctionalInterface} invoking
   *                       {@link ContactPrompt#createNewContact()}.
   */
  public AddCommand(Consumer<Contact> addAction, Supplier<Contact> contactBuilder) {
    this.addAction = addAction;
    this.contactBuilder = contactBuilder;
  }

  /**
   * Adds the new contact to the list.
   *
   * @return A status message confirming the record was added.
   */
  @Override
  public String execute() {
    Contact contact = contactBuilder.get();
    if (contact != null) {
      addAction.accept(contact);
    }
    return "The record added.";
  }
}