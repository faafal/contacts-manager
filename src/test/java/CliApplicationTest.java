import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.anyList;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.contains;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import db.ContactFileHandler;
import engine.ContactsEngine;
import entities.Contact;
import entities.Gender;
import entities.PersonProxy;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import util.ContactPrompt;
import util.IoHandler;

@ExtendWith(MockitoExtension.class)
class CliApplicationTest {


  private CliApplication cli;

  @Mock
  private Scanner sc;
  @Mock
  private ContactsEngine engine;
  @Mock
  private ContactPrompt prompt;
  @Mock
  private IoHandler io;
  @Mock
  private ContactFileHandler fileHandler;


  @TempDir
  private Path tempDir;

  @BeforeEach
  void setUp() {
    tempDir = tempDir.toAbsolutePath();
    cli = new CliApplication(engine, io, fileHandler, prompt);
  }

  @Test
  @DisplayName("Cli should successfully initialize contact list")
  void initializeContactList() throws IOException {
    PersonProxy personProxy = new PersonProxy(
        " ",
        " ",
        " ",
        LocalDateTime.now(),
        Gender.M,
        LocalDateTime.now(),
        LocalDateTime.now()
    );
    when(fileHandler.load()).thenReturn(List.of(personProxy));
    when(io.readLine(anyString())).thenReturn("exit");

    cli.start();
    verify(engine, times(1)).addContact(any(Contact.class));
  }

  @Nested
  class StartMethod {

    @BeforeEach
    void setUp() {
      when(fileHandler.load()).thenReturn(List.of());
    }

    @Test
    @DisplayName("Should call handleMainMenu()")
    void shouldCallHandleMainMenuMethod() throws IOException {
      when(io.readLine(anyString())).thenReturn("exit");
      cli.start();
      verify(io).readLine(contains("[menu] Enter action"));
    }

    @Test
    @DisplayName("Should call handleAdding()")
    void shouldCallHandleAddingMethod() throws IOException {
      when(io.readLine(contains("[menu]")))
          .thenReturn("add", "exit");

      Contact mockContact = mock(Contact.class);
      when(prompt.createNewContact()).thenReturn(mockContact);

      cli.start();

      verify(prompt, times(1)).createNewContact();
      verify(engine, times(1)).addContact(mockContact);
      verify(fileHandler, atLeastOnce()).save(any());
    }

    @Test
    @DisplayName("Should call handleSearching() flow correctly")
    void shouldCallHandleSearchingMethod() throws IOException {
      when(io.readLine(contains("[menu]"))).thenReturn("search", "exit");

      when(prompt.getSearchPhrase()).thenReturn("Jan");
      when(engine.search("Jan")).thenReturn(List.of());
      when(prompt.selectAction(anyList(), eq("search"))).thenReturn("back");

      cli.start();

      verify(prompt, times(1)).getSearchPhrase();
      verify(engine, times(1)).search("Jan");
      verify(prompt).selectAction(anyList(), eq("search"));
    }

    @Test
    @DisplayName("Should call handleListing() flow correctly")
    void shouldCallHandleListingMethod() throws IOException {
      when(io.readLine(contains("[menu]"))).thenReturn("list", "exit");

      List<Contact> mockList = List.of(mock(Contact.class));
      when(engine.getContactList()).thenReturn(mockList);
      when(prompt.selectFromList(mockList, "list")).thenReturn(null);

      cli.start();

      verify(engine, atLeastOnce()).getContactList();
      verify(prompt).selectFromList(eq(mockList), eq("list"));
    }

    @Test
    @DisplayName("Search 'again' action should loop back to phrase input")
    void shouldLoopSearchOnAgainAction() throws IOException {
      when(io.readLine(contains("[menu]"))).thenReturn("search", "exit");

      // Symulujemy: pierwsze wyszukiwanie -> again -> drugie wyszukiwanie -> back
      when(prompt.getSearchPhrase()).thenReturn("Jan", "Kowalski");
      when(engine.search(anyString())).thenReturn(List.of());
      when(prompt.selectAction(anyList(), eq("search")))
          .thenReturn("again", "back");

      cli.start();

      verify(prompt, times(2)).getSearchPhrase();
      verify(engine).search("Jan");
      verify(engine).search("Kowalski");
    }

    @Test
    @DisplayName("Selecting a contact from list should transition to Record View")
    void shouldTransitionToRecordViewFromListing() throws IOException {
      when(io.readLine(contains("[menu]"))).thenReturn("list", "exit");

      Contact mockContact = mock(Contact.class);
      List<Contact> mockList = List.of(mockContact);
      when(engine.getContactList()).thenReturn(mockList);
      when(prompt.selectFromList(mockList, "list")).thenReturn(mockContact);

      when(engine.getSelectedContact()).thenReturn(mockContact);

      when(io.readLine(contains("[record]"))).thenReturn("menu");

      cli.start();

      verify(engine).setSelectedContact(mockContact);
      verify(io).writeLine(mockContact.toString());
    }

    @Test
    @DisplayName("Count action should execute CountCommand and stay in Menu")
    void shouldHandleCountCommand() throws IOException {
      when(io.readLine(contains("[menu]"))).thenReturn("count", "exit");
      when(engine.getNumberOfContacts()).thenReturn(5);

      cli.start();

      verify(io).writeLine(contains("The Phone Book has 5 records"));
    }

    @Nested
    class RecordViewActions {

      @Mock
      private Contact mockContact;

      @BeforeEach
      void setUp() {
        when(engine.getSelectedContact()).thenReturn(mockContact);
      }

      @Test
      @DisplayName("Edit action should update field and save data")
      void shouldHandleEditActionInRecordView() throws IOException {
        when(io.readLine(contains("[menu]"))).thenReturn("list", "exit");
        when(prompt.selectFromList(anyList(), eq("list"))).thenReturn(mockContact);

        when(io.readLine(contains("[record]"))).thenReturn("edit", "menu");

        Consumer<String> mockSetter = mock(Consumer.class);
        when(mockContact.getEditableFields()).thenReturn(Map.of("name", mockSetter));
        when(io.readLine(contains("Select a field"))).thenReturn("name");
        when(io.readLine(contains("Enter name"))).thenReturn("Nowy Jan");

        cli.start();

        verify(mockSetter).accept("Nowy Jan");
        verify(fileHandler, atLeastOnce()).save(any());
        verify(io).writeLine("Saved");
      }

      @Test
      @DisplayName("Delete action should remove contact and return to menu")
      void shouldHandleDeleteActionInRecordView() throws IOException {
        when(io.readLine(contains("[menu]"))).thenReturn("list", "exit");
        when(prompt.selectFromList(anyList(), eq("list"))).thenReturn(mockContact);

        when(io.readLine(contains("[record]"))).thenReturn("delete");

        cli.start();

        verify(engine).removeContact(mockContact);
        verify(fileHandler, atLeastOnce()).save(any());
        verify(io).writeLine("Deleted");
      }
    }


  }

}
