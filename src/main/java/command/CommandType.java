package command;

import engine.ContactsEngine;
import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import util.ContactPrompt;

/**
 * Enum for different types of menu commands.
 */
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

  /**
   * Converts a string label to a CommandType.
   *
   * @param text The input label from user.
   * @return The matching CommandType or UNKNOWN.
   */
  public static CommandType fromLabel(String text) {
    String cleaned = (text == null) ? "" : text.trim().toLowerCase();
    return Arrays.stream(values())
        .filter(t -> t.label.equals(cleaned))
        .findFirst()
        .orElse(UNKNOWN);
  }

  /**
   * Returns a formatted list of available command labels.
   *
   * @return String of options in parentheses.
   */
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

  /**
   * Creates a new Command instance.
   *
   * @param engine The engine to use.
   * @param prompt The prompt to use.
   * @return A new Command object.
   */
  public Command create(ContactsEngine engine, ContactPrompt prompt) {
    return factory.apply(engine, prompt);
  }
}