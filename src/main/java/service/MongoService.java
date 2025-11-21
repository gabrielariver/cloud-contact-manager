package service;

import com.mongodb.client.*;
import model.Contact;
import org.bson.Document;
import io.github.cdimascio.dotenv.Dotenv;

/**
 * This class handles the connection to MongoDB Atlas
 * and the basic CRUD actions for contacts and notes.
 */
public class MongoService {

    private MongoCollection<Document> collection;
    private MongoCollection<Document> notesCollection;

    /**
     * Connects to MongoDB Atlas using a secure .env variable.
     */
    public MongoService() {

        // Load variables from .env
        Dotenv dotenv = Dotenv.load();

        String connectionString = dotenv.get("MONGODB_URI");

        if (connectionString == null) {
            throw new RuntimeException("❌ ERROR: Missing MONGODB_URI in .env file");
        }

        MongoClient client = MongoClients.create(connectionString);
        MongoDatabase database = client.getDatabase("cloudContactDB");

        // Contacts collection
        collection = database.getCollection("contacts");

        // Notes collection (SECOND TABLE)
        notesCollection = database.getCollection("notes");
    }

    /**
     * Saves a new contact into the database.
     */
    public void addContact(Contact contact) {
        Document doc = new Document("name", contact.getName())
                .append("email", contact.getEmail())
                .append("phone", contact.getPhone());

        collection.insertOne(doc);
        System.out.println("✔ Contact saved in the cloud!");
    }

    /**
     * Shows all saved contacts from MongoDB.
     */
    public void listContacts() {
        System.out.println("\n📌 Contacts in MongoDB:");
        for (Document doc : collection.find()) {
            System.out.println(doc.toJson());
        }
    }

    /**
     * Updates a contact's information based on the name.
     */
    public void updateContact(String name, String newEmail, String newPhone) {

        Document query = new Document("name", name);

        Document updateFields = new Document()
                .append("email", newEmail)
                .append("phone", newPhone);

        Document update = new Document("$set", updateFields);

        collection.updateOne(query, update);

        System.out.println("✔ Contact updated successfully!");
    }

    /**
     * Deletes a contact by name.
     */
    public void deleteContact(String name) {

        Document query = new Document("name", name);

        collection.deleteOne(query);

        System.out.println("✔ Contact deleted successfully!");
    }

    /**
     * Adds a note linked to a specific contact.
     */
    public void addNote(String contactName, String noteText, String date) {

        Document doc = new Document("contactName", contactName)
                .append("note", noteText)
                .append("date", date);

        notesCollection.insertOne(doc);

        System.out.println("✔ Note added for contact: " + contactName);
    }

    /**
     * Lists all notes associated with a contact.
     */
    public void listNotes(String contactName) {

        System.out.println("\n📌 Notes for: " + contactName);

        for (Document doc : notesCollection.find(new Document("contactName", contactName))) {
            System.out.println(doc.toJson());
        }
    }
}
