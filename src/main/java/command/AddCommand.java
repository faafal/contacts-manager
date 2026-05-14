package command;

import entities.Contact;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class AddCommand implements Command {

  private final Consumer<Contact> addAction;
  private final Supplier<Contact> contactBuilder;

  public AddCommand(Consumer<Contact> addAction, Supplier<Contact> contactBuilder) {
    this.addAction = addAction;
    this.contactBuilder = contactBuilder;
  }

  @Override
  public String execute() {
    Contact contact = contactBuilder.get();
    if (contact != null) {
      addAction.accept(contact);
    }
    return "The record added.";
  }
}