package engine;

import entities.Contact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public class ContactsEngine {

  private final List<Contact> contactList;
  private Contact selectedContact;

  public ContactsEngine() {
    this.contactList = new ArrayList<>();
  }

  public void addContact(Contact contact) {
    if (contact == null) {
      throw new IllegalArgumentException("Cannot add null contact");
    }
    contactList.add(contact);
  }

  public int getNumberOfContacts() {
    return contactList.size();
  }

  public List<Contact> getContactList() {
    return Collections.unmodifiableList(contactList);
  }

  public void removeContact(Contact contact) {
    contactList.remove(contact);
  }

  public List<Contact> search(String query) {
    Pattern pattern = Pattern.compile(query, Pattern.CASE_INSENSITIVE);
    return contactList.stream()
        .filter(token -> pattern.matcher(token.getSearchableString()).find())
        .toList();
  }

  public Contact getContact(int index) {
    try {
      return contactList.get(index);
    } catch (IndexOutOfBoundsException e) {
      return null;
    }
  }

  public Contact getSelectedContact() {
    return selectedContact;
  }

  public void setSelectedContact(Contact contact) {
    this.selectedContact = contact;
  }

}
