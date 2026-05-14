package command;

import entities.Contact;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.IntStream;

public final class ListCommand implements Command {

  private final Supplier<List<Contact>> contactProvider;

  public ListCommand(Supplier<List<Contact>> contactProvider) {
    this.contactProvider = contactProvider;
  }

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