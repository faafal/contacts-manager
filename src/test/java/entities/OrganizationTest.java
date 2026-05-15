package entities;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class OrganizationTest {

  private Organization organization;

  @BeforeEach
  void setUp() {
    String number = "999999999";
    String name = "Some organization name";
    String address = "Some random address";

    organization = new Organization(number, name, address);
  }

  @Test
  void getEditableFields() {
    Organization org = Mockito.spy(organization);

    var editableFields = org.getEditableFields();
    Set<String> keySet = editableFields.keySet();

    String testVal = "TestVal";
    for (String key : keySet) {
      editableFields.get(key).accept(testVal);
    }
    verify(org, times(3)).updateEditDate();
    assertAll(
        () -> assertEquals(testVal, org.getName()),
        () -> assertEquals(testVal, org.getAddress()),
        () -> assertEquals(testVal, org.getPhoneNumber())
    );
  }

  @Test
  @DisplayName("Should correctly print the object")
  void shouldPrintCorrectly() {
    String result = organization.toString();
    assertAll(
        () -> assertTrue(result.contains("Organization name: ")),
        () -> assertTrue(result.contains("Address: ")),
        () -> assertTrue(result.contains("Number: ")),
        () -> assertTrue(result.contains("Time created: ")),
        () -> assertTrue(result.contains("Time last edit: "))
    );


  }
}