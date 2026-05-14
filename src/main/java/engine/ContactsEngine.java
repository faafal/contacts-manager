package engine;

import entities.Contact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Manages the list of contacts and search logic.
 */
public class ContactsEngine {

  private final List<Contact> contactList;
  private Contact selectedContact;

  /**
   * Creates storage for {@link Contact}s.
   */
  public ContactsEngine() {
    this.contactList = new ArrayList<>();
  }

  /**
   * Adds a new contact to the list.
   *
   * @param contact The contact to add.
   */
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

  /**
   * Removes {@link Contact} from list.
   *
   * @param contact {@link Contact} to remove.
   */
  public void removeContact(Contact contact) {
    contactList.remove(contact);
  }

  /**
   * Searches for contacts based on a text query.
   *
   * @param query The text to search for.
   * @return A list of contacts that match the query.
   */
  public List<Contact> search(String query) {
    Pattern pattern = Pattern.compile(query, Pattern.CASE_INSENSITIVE);
    return contactList.stream()
        .filter(token -> pattern.matcher(token.getSearchableString()).find())
        .toList();
  }

  /**
   * Gets a contact by its index.
   *
   * @param index The list position.
   * @return Found contact or null.
   */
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
