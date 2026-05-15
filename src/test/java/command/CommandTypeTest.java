package command;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import engine.ContactsEngine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import util.ContactPrompt;

@ExtendWith(MockitoExtension.class)
class CommandTypeTest {

  @Mock
  ContactsEngine engine;
  @Mock
  ContactPrompt prompt;

  @Test
  @DisplayName("Should return command type object corresponding to parsed text")
  void shouldReturnCommandTypeObjectCorrespondingToParsedText() {
    assertAll(
        () -> assertEquals(CommandType.ADD, CommandType.fromLabel("add")),
        () -> assertEquals(CommandType.ADD, CommandType.fromLabel("ADD")),
        () -> assertEquals(CommandType.LIST, CommandType.fromLabel("list")),
        () -> assertEquals(CommandType.LIST, CommandType.fromLabel("LIST")),
        () -> assertEquals(CommandType.SEARCH, CommandType.fromLabel("search")),
        () -> assertEquals(CommandType.SEARCH, CommandType.fromLabel("SEARCH")),
        () -> assertEquals(CommandType.COUNT, CommandType.fromLabel("count")),
        () -> assertEquals(CommandType.COUNT, CommandType.fromLabel("COUNT")),
        () -> assertEquals(CommandType.EXIT, CommandType.fromLabel("exit")),
        () -> assertEquals(CommandType.EXIT, CommandType.fromLabel("EXIT")),
        () -> assertEquals(CommandType.UNKNOWN, CommandType.fromLabel("")),
        () -> assertEquals(CommandType.UNKNOWN, CommandType.fromLabel("some unknown command"))
    );

  }

  @Test
  @DisplayName("Option list should follow correct format")
  void optionListShouldFollowCorrectFormat() {
    String result = CommandType.getOptionsList();
    assertAll("Options list format validation",
        () -> assertTrue(result.startsWith("("), "Should start with an opening parenthesis"),
        () -> assertTrue(result.endsWith(")"), "Should end with a closing parenthesis"),
        () -> assertTrue(result.contains("add, list, search, count, exit"),
            "Commands should be in the correct order and properly formatted"),
        () -> assertFalse(result.contains("UNKNOWN"), "Should not contain the UNKNOWN enum name"),
        () -> assertFalse(result.contains("\"\""),
            "Should not contain the empty string label from UNKNOWN"),
        () -> assertFalse(result.toLowerCase().contains("unknown"),
            "Should not contain the word 'unknown'")
    );
  }

  @Test
  @DisplayName("Should return proper command implementation")
  void shouldReturnProperCommandImplementation() {
    assertAll(
        () -> assertEquals(AddCommand.class,
            CommandType.fromLabel("add").create(engine, prompt).getClass()),
        () -> assertEquals(ListCommand.class,
            CommandType.fromLabel("list").create(engine, prompt).getClass()),
        () -> assertEquals(SearchCommand.class,
            CommandType.fromLabel("search").create(engine, prompt).getClass()),
        () -> assertEquals(CountCommand.class,
            CommandType.fromLabel("count").create(engine, prompt).getClass()),
        () -> assertEquals(ExitCommand.class,
            CommandType.fromLabel("exit").create(engine, prompt).getClass()),
        () -> assertEquals(UnknownCommand.class,
            CommandType.fromLabel("").create(engine, prompt).getClass())
    );
  }
}