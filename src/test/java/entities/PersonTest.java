package entities;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PersonTest {

  private Person person;

  @BeforeEach
  void setUp() {
    String firstName = "John";
    String lastName = "Doe";
    String number = "999999999";
    LocalDateTime dateOfBirth = LocalDateTime.now();
    Gender gender = Gender.M;
    person = new Person(firstName, lastName, number, dateOfBirth, gender);
  }


  @Test
  void getEditableFields() {
    Person spiedPerson = Mockito.spy(person);

    var editableFields = spiedPerson.getEditableFields();

    String testVal = "TestVal";
    LocalDateTime testDateTime = LocalDateTime.now();
    Gender testGender = Gender.M;

    editableFields.get("name").accept(testVal);
    editableFields.get("surname").accept(testVal);
    editableFields.get("number").accept(testVal);
    editableFields.get("birth").accept(testDateTime.toString());
    editableFields.get("gender").accept(testGender.toString());

    verify(spiedPerson, times(5)).updateEditDate();
    assertAll(
        () -> assertEquals(testVal, spiedPerson.getFirstName()),
        () -> assertEquals(testVal, spiedPerson.getLastName()),
        () -> assertEquals(testGender, spiedPerson.getGender()),
        () -> assertEquals(testVal, spiedPerson.getPhoneNumber()),
        () -> assertEquals(testDateTime, spiedPerson.getBirthDate())
    );
  }

  @Test
  @DisplayName("Should correctly format toString and SearchableString with full and null data")
  void testStringRepresentations() {
    String phone = "123";
    String first = "John";
    String last = "Doe";
    LocalDateTime birth = LocalDateTime.of(1990, 5, 15, 12, 0);
    Gender gender = Gender.M;

    Person fullPerson = new Person(phone, first, last, birth, gender);

    assertAll("Verify representations with full data",
        () -> assertTrue(fullPerson.toString().contains("Birth date: " + birth)),
        () -> assertTrue(fullPerson.toString().contains("Gender: " + gender)),
        () -> assertTrue(fullPerson.getSearchableString().contains(phone)),
        () -> assertTrue(fullPerson.getSearchableString().contains(birth.toString()))
    );

    String emptyPhone = "";
    String firstEmpty = "Jan";
    String lastEmpty = "K";
    String noDataLabel = "[no data]";

    Person emptyPerson = new Person(emptyPhone, firstEmpty, lastEmpty, null, null);

    assertAll("Verify representations with missing optional data",
        () -> assertTrue(emptyPerson.toString().contains("Birth date: " + noDataLabel)),
        () -> assertTrue(emptyPerson.toString().contains("Number: " + noDataLabel)),
        () -> assertFalse(emptyPerson.getSearchableString().contains("null"),
            "Searchable string should not contain 'null' text")
    );
  }


  @Test
  @DisplayName("Should handle invalid birth date and gender in Person")
  void shouldHandleInvalidDataInPerson() {
    Person p = new Person("123", "Jan", "K", null, null);
    var fields = p.getEditableFields();

    fields.get("birth").accept("not-a-date");
    assertNull(p.getBirthDate(), "Birth date should be null after error");

    fields.get("gender").accept("X");
    assertNull(p.getGender(), "Gender should remain unchanged or null after error");
  }


}