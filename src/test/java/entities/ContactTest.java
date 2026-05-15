package entities;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import java.util.function.Consumer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ContactTest {

  static Contact createContact(String phoneNumber) {
    return new Contact(phoneNumber) {
      @Override
      public Map<String, Consumer<String>> getEditableFields() {
        return Map.of();
      }

      @Override
      public String getName() {
        return "";
      }

      @Override
      public String getSearchableString() {
        return "";
      }
    };
  }

  @Test
  @DisplayName("Should correctly validate phone numbers")
  void testValidatePhoneNumber() {
    assertAll(
        "Phone number validation cases",
        () -> assertEquals("+48 (123) 456-789", createContact("+48 (123) 456-789").getPhoneNumber(),
            "Standard international with parens on 2nd group should be valid"),
        () -> assertEquals("(123) 456 789", createContact("(123) 456 789").getPhoneNumber(),
            "Parens on 1st group should be valid"),
        () -> assertEquals("123-456-789", createContact("123-456-789").getPhoneNumber(),
            "Dashes as separators should be valid"),
        () -> assertEquals("555", createContact("555").getPhoneNumber(),
            "Single group should be valid"),
        () -> assertEquals("+a (b1) c2-D3", createContact("+a (b1) c2-D3").getPhoneNumber(),
            "Letters and numbers should be valid"),
        () -> assertEquals("+1", createContact("+1").getPhoneNumber(),
            "Single digit with plus should be valid"),

        () -> assertEquals("", createContact("(123) (456) 789").getPhoneNumber(),
            "More than one group in parens is invalid"),
        () -> assertEquals("", createContact("123 (456) (789)").getPhoneNumber(),
            "More than one group in parens is invalid"),
        () -> assertEquals("", createContact("(123 456) 789").getPhoneNumber(),
            "Spaces inside parens are invalid"),
        () -> assertEquals("", createContact("123 (4) 56").getPhoneNumber(),
            "Group in parens (if not 1st) must be at least 2 chars"),
        () -> assertEquals("", createContact("123 4 56").getPhoneNumber(),
            "Subsequent groups must be at least 2 chars"),
        () -> assertEquals("", createContact("++123").getPhoneNumber(), "Double plus is invalid"),
        () -> assertEquals("", createContact("123 # 456").getPhoneNumber(),
            "Special characters other than space/dash are invalid"),
        () -> assertEquals("", createContact("()").getPhoneNumber(), "Empty parens are invalid"),
        () -> assertEquals("", createContact("(123").getPhoneNumber(),
            "Unclosed parens are invalid")
    );
  }

}