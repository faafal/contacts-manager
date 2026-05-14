package db;

import entities.Contact;
import entities.ContactProxy;
import entities.OrgProxy;
import entities.Organization;
import entities.Person;
import entities.PersonProxy;
import java.util.List;

public class ContactSerializer {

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

  public static List<Contact> fromProxy(List<ContactProxy> proxies) {
    return proxies.stream()
        .map(p -> {
          if (p instanceof PersonProxy pp) {
            return new Person(
                pp.phoneNumber(),
                pp.firstName(),
                pp.lastName(),
                pp.birthDate(),
                pp.gender());
          } else {
            OrgProxy oo = (OrgProxy) p;
            return new Organization(
                oo.phoneNumber(),
                oo.organizationName(),
                oo.address());
          }
        })
        .toList();
  }
}