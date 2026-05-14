package db;

import entities.ContactProxy;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 *  Handles reading and writing data to a file.
 */
public class ContactFileHandler {

  private final String filePath;

  /**
   * Creates a handler for a specific file.
   *
   * @param filePath Path to the database file.
   */
  public ContactFileHandler(String filePath) {
    this.filePath = filePath;
  }

  /**
   * Saves contact proxies to the database file.
   *
   * @param data List of proxies to save.
   */
  public void save(List<ContactProxy> data) {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
      oos.writeObject(data);
    } catch (IOException e) {
      System.out.println("Could not save contacts to file");
    }
  }

  /**
   * Loads contact proxies from the database file.
   *
   * @return List of loaded proxies.
   */
  public List<ContactProxy> load() {
    File file = new File(filePath);
    if (!file.exists()) {
      return new ArrayList<>();
    }

    try (FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis)) {
      return (List<ContactProxy>) ois.readObject();
    } catch (IOException | ClassNotFoundException e) {
      return new ArrayList<>();
    }
  }
}