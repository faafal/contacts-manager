import db.ContactFileHandler;
import engine.ContactsEngine;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import util.ContactPrompt;
import util.IoHandler;

public class Main {

  public static void main(String[] args) {
    String fileName = args.length > 0 ? args[0] : null;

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
