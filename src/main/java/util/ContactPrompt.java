package util;

import entities.Contact;
import entities.Gender;
import entities.Organization;
import entities.Person;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.IntStream;

public class ContactPrompt {

  private final IoHandler io;

  public ContactPrompt(IoHandler io) {
    this.io = io;
  }

  public Contact createNewContact() {
    String type = io.askUntilValid(
        "Enter the type (person, organization): > ",
        t -> t.equals("person") || t.equals("organization"),
        "Invalid type!"
    );

    return switch (type) {
      case "person" -> createPerson();
      case "organization" -> createOrganization();
      default -> throw new IllegalStateException("Unexpected type: " + type);
    };
  }

  private Person createPerson() {
    String phoneNumber = io.askUntilValid("Enter the number: > ",
        Validator::validatePhoneNumber, "Wrong number format!");
    String firstName = io.askUntilValid("Enter the name: > ", t -> true, "");
    String lastName = io.askUntilValid("Enter the surname: > ", t -> true, "");
    LocalDateTime birthDate = io.readDateTime("Enter the birth date: > ", "Bad birth date!");
    Gender gender = io.readEnum("Enter the gender (M, F): > ", Gender.class, "Bad gender!");

    return new Person(phoneNumber, firstName, lastName, birthDate, gender);
  }

  private Organization createOrganization() {
    String phoneNumber = io.askUntilValid("Enter the number: > ",
        Validator::validatePhoneNumber, "Wrong number format!");
    String name = io.askUntilValid("Enter the name: > ", t -> true, "");
    String address = io.askUntilValid("Enter the address: > ", t -> true, "");
    return new Organization(phoneNumber, name, address);
  }

  public Contact selectFromList(List<Contact> results, String context) {
    if (results.isEmpty()) {
      io.writeLine("No results found.");
      return null;
    }

    IntStream.range(0, results.size()).forEach(index -> {
      io.writeLine((index + 1) + ". " + results.get(index).getName());
    });

    while (true) {
      String action = io.readLine("\n[" + context + "] Enter action (number, back): > ");

      if ("back".equals(action)) {
        return null;
      }

      if (action.matches("\\d+")) {
        int index = Integer.parseInt(action) - 1;
        if (index >= 0 && index < results.size()) {
          return results.get(index);
        }
      }
      io.writeLine("Invalid action!");
    }
  }

  public String selectAction(List<Contact> results, String context) {
    if (results.isEmpty()) {
      io.writeLine("No results found.");
      return "back";
    }

    IntStream.range(0, results.size()).forEach(i ->
        io.writeLine((i + 1) + ". " + results.get(i).getName())
    );

    String options = context.equals("search") ? "number, back, again" : "number, back";

    while (true) {
      String action = io.readLine("\n[" + context + "] Enter action (" + options + "): > ");

      if ("back".equals(action) || "again".equals(action)) {
        return action;
      }

      if (action.matches("\\d+")) {
        int index = Integer.parseInt(action) - 1;
        if (index >= 0 && index < results.size()) {
          return action;
        }
      }
      io.writeLine("Invalid action!");
    }
  }

  public String getSearchPhrase() {
    return io.readLine("Enter search query: > ");
  }
}