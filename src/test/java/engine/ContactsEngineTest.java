package engine;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;

import entities.Contact;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ContactsEngineTest {


  private ContactsEngine engine;
  @Mock
  private Contact contact;

  @BeforeEach
  void setUp() {
    engine = new ContactsEngine();
  }

  @Test
  void addContact() {
    engine.addContact(contact);
    assertThrows(IllegalArgumentException.class, () -> engine.addContact(null));
  }

  @Test
  void getNumberOfContacts() {
    engine.addContact(contact);
    assertEquals(1, engine.getNumberOfContacts());
  }

  @Test
  void getContactList() {
    engine.addContact(contact);
    assertEquals(1, engine.getContactList().size());
    assertTrue(engine.getContactList().contains(contact));
  }

  @Test
  void removeContact() {
    engine.addContact(contact);
    engine.removeContact(contact);
    assertEquals(0, engine.getContactList().size());
    assertFalse(engine.getContactList().contains(contact));
  }

  @Test
  void getContact() {
    engine.addContact(contact);
    assertEquals(contact, engine.getContact(0));

    assertNull(engine.getContact(999));

  }

  @Test
  @DisplayName("Should return results containing contact when search phrase matches")
  void shouldReturnResultsWhenSearchMatches() {
    String searchPhrase = "Test";
    engine.addContact(contact);
    given(contact.getSearchableString()).willReturn(searchPhrase);

    List<Contact> results = engine.search(searchPhrase);

    assertAll("Verify search results",
        () -> assertFalse(results.isEmpty(), "Results should not be empty"),
        () -> assertTrue(results.contains(contact), "Results should contain the matched contact")
    );
  }

  @Test
  @DisplayName("Should correctly set and get selected contact")
  void shouldGetAndSetSelectedContact() {
    engine.addContact(contact);
    engine.setSelectedContact(contact);

    assertEquals(contact, engine.getSelectedContact(),
        "Getter should return the contact that was previously set");
  }
}