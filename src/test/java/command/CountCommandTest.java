package command;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CountCommandTest {

  @Test
  @DisplayName("Should print message correctly")
  void shouldPrintCorrectly() {
    CountCommand command = new CountCommand(() -> 1);
    String result = command.execute();
    assertTrue(result.contains("1"));
    assertTrue(result.endsWith("record."));

    command = new CountCommand(() -> 2);
    result = command.execute();
    assertTrue(result.contains("2"));
    assertTrue(result.endsWith("records."));

    command = new CountCommand(() -> 0);
    result = command.execute();
    assertTrue(result.contains("0"));
    assertTrue(result.endsWith("records."));
  }
}