// Module 2 - Cloud Contact Manager project
// Author: Gabriela Rivera
// Date: 20/11/2025

package app;

import java.util.Scanner;
import model.Contact;
import service.MongoService;

/**
 * Main class of the program.
 * This class shows the menu and calls the MongoService methods.
 */
public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MongoService mongoService = new MongoService();

        int option = 0;

        // Main loop
        while (option != 5) {

            System.out.println("\n=== CLOUD CONTACT MANAGER ===");
            System.out.println("1. Add Contact");
            System.out.println("2. List Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.println("6. Add Note");
            System.out.println("7. List Notes");
            System.out.print("Choose an option: ");

            option = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (option) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter phone: ");
                    String phone = scanner.nextLine();

                    Contact contact = new Contact(name, email, phone);
                    mongoService.addContact(contact);
                    break;

                case 2:
                    mongoService.listContacts();
                    break;

                case 3:
                    System.out.print("Enter the name of the contact to update: ");
                    String nameToUpdate = scanner.nextLine();

                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();

                    System.out.print("Enter new phone: ");
                    String newPhone = scanner.nextLine();

                    mongoService.updateContact(nameToUpdate, newEmail, newPhone);
                    break;

                case 4:
                    System.out.print("Enter the name of the contact to delete: ");
                    String nameToDelete = scanner.nextLine();

                    mongoService.deleteContact(nameToDelete);
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;
                case 6:
                    System.out.print("Enter contact name: ");
                    String cName = scanner.nextLine();

                    System.out.print("Write a note: ");
                    String noteText = scanner.nextLine();

                    System.out.print("Enter date: ");
                    String date = scanner.nextLine();

                    mongoService.addNote(cName, noteText, date);
                    break;
                case 7:
                    System.out.print("Enter contact name: ");
                    String nameNotes = scanner.nextLine();

                    mongoService.listNotes(nameNotes);
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}
