package util;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import entities.Contact;
import entities.Gender;
import entities.Organization;
import entities.Person;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ContactPromptTest {

  @Mock
  private IoHandler io;

  @InjectMocks
  private ContactPrompt prompt;

  @Test
  @DisplayName("Should return search phrase")
  void shouldReturnSearchPhrase() {
    String expectedPhrase = "query";
    given(io.readLine(anyString())).willReturn(expectedPhrase);
    assertEquals(expectedPhrase, prompt.getSearchPhrase());
  }

  @Nested
  @DisplayName("Tests for createNewContact")
  class CreateNewContactTests {

    @Test
    @DisplayName("Should show error when type is invalid before selecting person")
    void shouldShowErrorOnInvalidType() {
      String invalid = "invalid";
      String personType = "person";

      when(io.askUntilValid(anyString(), any(), anyString())).thenCallRealMethod();
      when(io.readLine(anyString())).thenReturn(
          invalid,
          personType,
          "123", "Jan", "K", "2000-01-01T10:00", "M"
      );

      prompt.createNewContact();
      verify(io).writeLine("Invalid type!");
    }

    @Test
    @DisplayName("Should create Person even if date and gender are invalid")
    void shouldCreatePersonWithInvalidOptionalData() {
      String personType = "person";
      String name = "Jan";
      String surname = "Kowalski";

      given(io.askUntilValid(anyString(), any(), anyString()))
          .willReturn(personType, "123", name, surname);

      given(io.readDateTime(anyString(), anyString())).willReturn(null);
      given(io.readEnum(anyString(), eq(Gender.class), anyString())).willReturn(null);

      Contact result = prompt.createNewContact();

      Person person = (Person) result;
      assertAll("Verify person with bad optional data",
          () -> assertNull(person.getBirthDate()),
          () -> assertNull(person.getGender()),
          () -> verify(io).readDateTime(anyString(), eq("Bad birth date!")),
          () -> verify(io).readEnum(anyString(), eq(Gender.class), eq("Bad gender!"))
      );
    }


    @Test
    @DisplayName("Should create Organization")
    void shouldCreateOrganization() {
      String orgName = "Google";
      given(io.askUntilValid(anyString(), any(), anyString()))
          .willReturn("organization", "555-666", orgName, "Mountain View");

      Contact result = prompt.createNewContact();

      assertAll("Verify organization creation",
          () -> assertInstanceOf(Organization.class, result),
          () -> assertEquals(orgName, result.getName())
      );
    }

    @Test
    @DisplayName("Should throw exception when wrong type parsed internally")
    void shouldThrowExceptionOnWrongType() {
      given(io.askUntilValid(anyString(), any(), anyString()))
          .willReturn("unknown type");

      assertThrows(IllegalStateException.class, () -> prompt.createNewContact());
    }
  }

  @Nested
  @DisplayName("Tests for selectFromList")
  class SelectFromListTests {

    @Test
    @DisplayName("Should return null if list is empty")
    void shouldReturnNullForEmptyList() {
      Contact result = prompt.selectFromList(Collections.emptyList(), "list");
      assertNull(result);
      verify(io).writeLine("No results found.");
    }

    @Test
    @DisplayName("Should return null when user types 'back'")
    void shouldReturnNullOnBack() {
      List<Contact> contacts = List.of(new Organization("1", "Org", "Addr"));
      given(io.readLine(anyString())).willReturn("back");

      assertNull(prompt.selectFromList(contacts, "list"));
    }

    @Test
    @DisplayName("Should show error for invalid inputs (text, out of range) and then succeed")
    void shouldHandleRetryOnInvalidInputs() {
      String targetName = "Target";
      List<Contact> contacts = List.of(new Organization("1", targetName, "Addr"));

      when(io.readLine(anyString())).thenReturn("abc", "99", "1");

      Contact result = prompt.selectFromList(contacts, "list");

      assertAll("Verify selection with retries",
          () -> assertNotNull(result),
          () -> assertEquals(targetName, result.getName()),
          () -> verify(io, times(2)).writeLine("Invalid action!")
      );
    }
  }

  @Nested
  @DisplayName("Tests for selectAction")
  class SelectActionTests {

    @Test
    @DisplayName("Should return 'back' for empty results")
    void shouldReturnBackForEmptyResults() {
      assertEquals("back", prompt.selectAction(Collections.emptyList(), "search"));
    }

    @Test
    @DisplayName("Should handle 'again' action in search context")
    void shouldHandleAgainInSearch() {
      List<Contact> contacts = List.of(mock(Contact.class));
      given(io.readLine(anyString())).willReturn("again");

      assertEquals("again", prompt.selectAction(contacts, "search"));
    }

    @Test
    @DisplayName("Should show error for out of range index then return valid action")
    void shouldHandleInvalidIndex() {
      List<Contact> list = List.of(mock(Contact.class));
      when(io.readLine(anyString())).thenReturn("5", "1");

      String result = prompt.selectAction(list, "search");

      assertEquals("1", result);
      verify(io).writeLine("Invalid action!");
    }
  }
}