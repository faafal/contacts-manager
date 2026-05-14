import command.Command;
import command.CommandType;
import db.ContactFileHandler;
import db.ContactSerializer;
import engine.ContactsEngine;
import entities.Contact;
import entities.ContactProxy;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import util.AppState;
import util.ContactPrompt;
import util.IoHandler;

/**
 * Main class that controls the application flow.
 */
public class CliApplication {

  private final ContactsEngine engine;
  private final IoHandler io;
  private final ContactPrompt prompt;
  private final ContactFileHandler fileHandler;

  /**
   * Creates the application with all needed services.
   *
   * @param contactsEngine The engine to manage contacts.
   * @param io The handler for input and output.
   * @param fileHandler The handler for saving and loading files.
   * @param prompt The prompt to ask user for data.
   */
  public CliApplication(
      final ContactsEngine contactsEngine,
      final IoHandler io,
      final ContactFileHandler fileHandler,
      final ContactPrompt prompt
  ) {
    this.engine = contactsEngine;
    this.io = io;
    this.prompt = prompt;
    this.fileHandler = fileHandler;
  }

  /**
   * Starts the main application loop.
   *
   * @throws IOException If there is an error with file operations.
   */
  public void start() throws IOException {
    // Initialize contacts
    List<ContactProxy> contactsProxy = fileHandler.load();
    List<Contact> contacts = ContactSerializer.fromProxy(contactsProxy);
    IntStream.range(0, contacts.size()).forEach(i -> {
      engine.addContact(contacts.get(i));
    });

    AppState context = AppState.MENU;

    while (context != AppState.EXIT) {
      context = switch (context) {
        case AppState.MENU -> handleMainMenu();
        case AppState.ADDING -> handleAdding();
        case AppState.SEARCHING -> handleSearching();
        case AppState.RECORD_VIEW -> handleRecordView();
        case AppState.LISTING -> handleListing();
        default -> AppState.EXIT;
      };
    }
  }

  private AppState handleMainMenu() throws IOException {
    String input = io.readLine("[menu] Enter action " + CommandType.getOptionsList() + " : > ");
    CommandType type = CommandType.fromLabel(input);

    if (type == CommandType.COUNT) {
      Command command = type.create(engine, prompt);
      io.writeLine(command.execute());
      return AppState.MENU;
    }

    return switch (type) {
      case ADD -> AppState.ADDING;
      case SEARCH -> AppState.SEARCHING;
      case EXIT -> AppState.EXIT;
      case LIST -> AppState.LISTING;
      default -> AppState.MENU;
    };
  }

  private AppState handleAdding() throws IOException {
    Command command = CommandType.ADD.create(engine, prompt);
    command.execute();
    saveData();
    return AppState.MENU;
  }

  private AppState handleSearching() throws IOException {
    Command searchCommand = CommandType.SEARCH.create(engine, prompt);

    while (true) {
      String action = searchCommand.execute();

      if ("back".equals(action)) {
        return AppState.MENU;
      }

      if (!"again".equals(action)) {
        return AppState.RECORD_VIEW;
      }
    }
  }

  private AppState handleListing() {
    List<Contact> results = engine.getContactList();

    Contact selected = prompt.selectFromList(results, "list");

    if (selected != null) {
      engine.setSelectedContact(selected);
      return AppState.RECORD_VIEW;
    }
    return AppState.MENU;
  }

  private AppState handleRecordView() throws IOException {
    Contact contact = engine.getSelectedContact();
    if (contact == null) {
      return AppState.MENU;
    }

    io.writeLine(contact.toString());
    String action = io.readLine("\n[record] Enter action (edit, delete, menu): > ");

    switch (action) {
      case "edit" -> {
        Map<String, Consumer<String>> fields = contact.getEditableFields();
        String field =
            io.readLine("Select a field (" + String.join(", ", fields.keySet()) + "): > ");
        if (fields.containsKey(field)) {
          String newValue = io.readLine("Enter " + field + ": > ");
          fields.get(field).accept(newValue);
          saveData();
          io.writeLine("Saved");
        }
        return AppState.RECORD_VIEW;
      }
      case "delete" -> {
        engine.removeContact(contact);
        saveData();
        io.writeLine("Deleted");
        return AppState.MENU;
      }
      default -> {
        return AppState.MENU;
      }
    }
  }

  /**
   * Saves contacts list to disk.
   */
  public void saveData() {
    List<ContactProxy> proxies = ContactSerializer.toProxy(engine.getContactList());
    fileHandler.save(proxies);
  }
}
