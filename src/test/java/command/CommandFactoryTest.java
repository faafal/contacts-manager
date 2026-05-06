package command;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CommandFactoryTest {

  @Test
  @DisplayName("Should return proper command")
  void createCommand() {
    assertAll(
        () -> assertEquals(AddCommand.class, CommandFactory.create("add").getClass()),
        () -> assertEquals(ListCommand.class, CommandFactory.create("list").getClass()),
        () -> assertEquals(SearchCommand.class, CommandFactory.create("search").getClass()),
        () -> assertEquals(CountCommand.class, CommandFactory.create("count").getClass()),
        () -> assertEquals(ExitCommand.class, CommandFactory.create("exit").getClass()),
        () -> assertEquals(UnknownCommand.class, CommandFactory.create("invalid value").getClass())
    );
  }
}