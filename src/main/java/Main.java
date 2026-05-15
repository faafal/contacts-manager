import db.ContactFileHandler;
import engine.ContactsEngine;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import util.ContactPrompt;
import util.IoHandler;

/**
 * Main entry point class for the Phone Book application.
 */
public class Main {

  /**
   * Starts the program and initializes core components.
   *
   * @param args Command line arguments for file path.
   */
  public static void main(String[] args) {
    String fileName = args.length > 0 ? args[0] : "contacts.db";

    IoHandler ioHandler = new IoHandler(new Scanner(System.in, StandardCharsets.UTF_8));
    CliApplication app = new CliApplication(
        new ContactsEngine(),
        ioHandler,
        new ContactFileHandler(fileName),
        new ContactPrompt(ioHandler)
    );
    try {
      app.start();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
