package db;

import entities.Contact;
import entities.ContactProxy;
import entities.OrgProxy;
import entities.Organization;
import entities.Person;
import entities.PersonProxy;
import java.util.List;

/**
 * Helper to convert contacts for saving.
 */
public class ContactSerializer {

  /**
   * Converts contacts to serializable proxies.
   *
   * @param contacts List of domain contacts.
   * @return List of proxies.
   */
  public static List<ContactProxy> toProxy(List<Contact> contacts) {
    return contacts.stream()
        .<ContactProxy>map(c -> {
          if (c instanceof Person p) {
            return new PersonProxy(
                p.getFirstName(),
                p.getLastName(),
                p.getPhoneNumber(),
                p.getBirthDate(),
                p.getGender(),
                p.getCreationDate(),
                p.getLastEditDate()
            );
          } else {
            Organization o = (Organization) c;
            return new OrgProxy(
                o.getName(),
                o.getAddress(),
                o.getPhoneNumber(),
                o.getCreationDate(),
                o.getLastEditDate()
            );
          }
        })
        .toList();
  }

  /**
   * Converts proxies back to domain contact objects.
   *
   * @param proxies List of proxies from file.
   * @return List of contacts.
   */
  public static List<Contact> fromProxy(List<ContactProxy> proxies) {
    return proxies.stream()
        .map(p -> {
          if (p instanceof PersonProxy pp) {
            return new Person(
                pp.phoneNumber(),
                pp.firstName(),
                pp.lastName(),
                pp.birthDate(),
                pp.created(),
                pp.edited(),
                pp.gender());
          } else {
            OrgProxy oo = (OrgProxy) p;
            return new Organization(
                oo.phoneNumber(),
                oo.organizationName(),
                oo.address(),
                oo.created(),
                oo.edited());
          }
        })
        .toList();
  }
}