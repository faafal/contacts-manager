package db;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import entities.Contact;
import entities.ContactProxy;
import entities.Gender;
import entities.OrgProxy;
import entities.Organization;
import entities.Person;
import entities.PersonProxy;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ContactSerializerTest {

  @Test
  @DisplayName("Should correctly map Person to PersonProxy and back")
  void personMappingTest() {
    LocalDateTime birth = LocalDateTime.of(1990, 5, 15, 12, 0);
    String number = "123";
    String name = "John";
    String lastName = "Doe";
    Gender gender = Gender.M;

    Person original = new Person(number, name, lastName, birth, gender);

    List<ContactProxy> proxies = ContactSerializer.toProxy(List.of(original));

    assertEquals(1, proxies.size());
    assertInstanceOf(PersonProxy.class, proxies.get(0));

    PersonProxy pp = (PersonProxy) proxies.get(0);
    assertEquals(name, pp.firstName());
    assertEquals(gender, pp.gender());

    List<Contact> back = ContactSerializer.fromProxy(proxies);
    Person restored = (Person) back.get(0);

    assertEquals(name + " " + lastName, restored.getName());
    assertEquals(birth, restored.getBirthDate());
    assertEquals(number, restored.getPhoneNumber());
  }

  @Test
  @DisplayName("Should correctly map Organization to OrgProxy and back")
  void organizationMappingTest() {
    String number = "555";
    String organizationName = "Pizzeria";
    String address = "Some random street";

    Organization original = new Organization(number, organizationName, address);

    List<ContactProxy> proxies = ContactSerializer.toProxy(List.of(original));

    assertEquals(1, proxies.size());
    assertInstanceOf(OrgProxy.class, proxies.get(0));

    OrgProxy op = (OrgProxy) proxies.get(0);
    assertEquals(organizationName, op.organizationName());

    List<Contact> back = ContactSerializer.fromProxy(proxies);
    Organization restored = (Organization) back.get(0);

    assertEquals(organizationName, restored.getOrganizationName());
    assertEquals(address, restored.getAddress());
    assertEquals(number, restored.getPhoneNumber());
  }

  @Test
  @DisplayName("Should handle empty lists without errors")
  void emptyListTest() {
    List<ContactProxy> proxies = ContactSerializer.toProxy(List.of());
    assertTrue(proxies.isEmpty());

    List<Contact> contacts = ContactSerializer.fromProxy(List.of());
    assertTrue(contacts.isEmpty());
  }
}