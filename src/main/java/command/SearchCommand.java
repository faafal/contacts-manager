package command;

import engine.ContactsEngine;
import entities.Contact;
import java.util.List;
import util.ContactPrompt;

/**
 * Handles the logic for a specific menu action.
 */
public final class SearchCommand implements Command {

  private final ContactsEngine engine;
  private final ContactPrompt prompt;

  /**
   * Creates a {@link Command} which when executed
   * searches contact with matching searched phrase.
   *
   * @param engine {@link ContactsEngine} {@link Contact} storage.
   * @param prompt {@link ContactPrompt} helper.
   */
  public SearchCommand(ContactsEngine engine, ContactPrompt prompt) {
    this.engine = engine;
    this.prompt = prompt;
  }

  /**
   * Handles the search process.
   */
  @Override
  public String execute() {
    String phrase = prompt.getSearchPhrase();
    List<Contact> results = engine.search(phrase);
    String action = prompt.selectAction(results, "search");

    if (action.matches("\\d+")) {
      int index = Integer.parseInt(action) - 1;
      engine.setSelectedContact(results.get(index));
    }

    return action;
  }
}