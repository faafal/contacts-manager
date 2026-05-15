package util;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class IOHandlerTest {

  private final PrintStream originalOut = System.out;
  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  @Mock
  Scanner scanner;
  private IoHandler ioHandler;

  @BeforeEach
  void setUp() {
    ioHandler = new IoHandler(scanner);
    System.setOut(new PrintStream(outContent));
  }

  @AfterEach
  void tearDown() {
    System.setOut(originalOut);
  }

  @Test
  @DisplayName("Should print parsed message and get user input")
  void shouldPrintParsedMessageAndGetUserInput() {
    String testInput = "test input";
    given(scanner.nextLine()).willReturn(testInput);

    assertAll(
        () -> assertEquals(testInput, ioHandler.readLine(testInput)),
        () -> assertEquals(testInput, outContent.toString().trim())
    );
  }

  @Test
  @DisplayName("Should correctly print parsed message")
  void shouldCorrectlyPrintParsedMessage() {
    String testInput = "test input";
    ioHandler.writeLine(testInput);
    assertEquals(testInput, outContent.toString().trim());
  }

  @Test
  @DisplayName("Should ask until input is valid")
  void shouldAskUntilInputIsValid() {
    String message = "message";
    String testInput = "test input";
    String expectedOutput = "correct value";
    given(scanner.nextLine()).willReturn(testInput, expectedOutput);

    String result = ioHandler.askUntilValid(message, t -> t.equals(expectedOutput), "error");
    assertEquals(expectedOutput, result);
  }
}