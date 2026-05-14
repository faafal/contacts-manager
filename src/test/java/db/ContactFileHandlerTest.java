package db;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

import entities.Contact;
import entities.ContactProxy;
import entities.PersonProxy;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ContactFileHandlerTest {

  @Mock
  Contact contact;

  @Test
  @DisplayName("Should return empty list when file is corrupted")
  void shouldThrowException(@TempDir Path tempDir) throws IOException {
    File file = new File(tempDir.toFile(), "locked.db");
    ContactFileHandler handler = new ContactFileHandler(file.getAbsolutePath());

    List<ContactProxy> resultTwo = handler.load();
    assertTrue(resultTwo.isEmpty());

    file.createNewFile();
    file.setReadable(false);

    List<ContactProxy> result = handler.load();

    assertTrue(result.isEmpty());
  }

  @Test
  @DisplayName("Should successfully save ContactProxy list to file")
  void shouldSaveToFile(@TempDir Path tempDir) throws IOException {
    Path filePath = tempDir.resolve("persistence.db");
    ContactFileHandler handler = new ContactFileHandler(filePath.toString());

    List<ContactProxy> data = List.of(
        new PersonProxy("Jan", "K", "123", null, null, LocalDateTime.now(), LocalDateTime.now())
    );

    handler.save(data);

    assertAll(
        () -> assertTrue(Files.exists(filePath), "Database file should be created"),
        () -> assertTrue(Files.size(filePath) > 0, "Database file should contain data")
    );
  }


}