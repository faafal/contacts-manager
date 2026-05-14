package command;

import engine.ContactsEngine;
import entities.Contact;
import java.util.List;
import util.ContactPrompt;

public final class SearchCommand implements Command {

  private final ContactsEngine engine;
  private final ContactPrompt prompt;

  public SearchCommand(ContactsEngine engine, ContactPrompt prompt) {
    this.engine = engine;
    this.prompt = prompt;
  }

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