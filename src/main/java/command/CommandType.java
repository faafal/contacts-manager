package command;

import engine.ContactsEngine;
import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import util.ContactPrompt;

public enum CommandType {
  ADD("add", (engine, prompt) -> new AddCommand(engine::addContact, prompt::createNewContact)),
  LIST("list", (engine, prompt) -> new ListCommand(engine::getContactList)),
  SEARCH("search", SearchCommand::new),
  COUNT("count", (engine, prompt) -> new CountCommand(engine::getNumberOfContacts)),
  EXIT("exit", (engine, prompt) -> new ExitCommand(() -> System.exit(0))),
  UNKNOWN("", (engine, prompt) -> new UnknownCommand());

  private final String label;
  private final BiFunction<ContactsEngine, ContactPrompt, Command> factory;

  CommandType(String label, BiFunction<ContactsEngine, ContactPrompt, Command> factory) {
    this.label = label;
    this.factory = factory;
  }

  public static CommandType fromLabel(String text) {
    String cleaned = (text == null) ? "" : text.trim().toLowerCase();
    return Arrays.stream(values())
        .filter(t -> t.label.equals(cleaned))
        .findFirst()
        .orElse(UNKNOWN);
  }

  public static String getOptionsList() {
    StringBuilder builder = new StringBuilder();
    builder.append("(");
    String options = Arrays.stream(values())
        .filter(token -> !token.equals(UNKNOWN))
        .map(token -> token.toString().toLowerCase())
        .collect(Collectors.joining(", "));
    builder.append(options);
    builder.append(")");
    return builder.toString();
  }

  @Override
  public String toString() {
    return label;
  }

  public Command create(ContactsEngine engine, ContactPrompt prompt) {
    return factory.apply(engine, prompt);
  }
}