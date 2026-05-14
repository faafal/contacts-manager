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

public class ContactFileHandler {

  private final String filePath;

  public ContactFileHandler(String filePath) {
    this.filePath = filePath;
  }

  public void save(List<ContactProxy> data) {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
      oos.writeObject(data);
    } catch (IOException e) {
      System.out.println("Could not save contacts to file");
    }
  }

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