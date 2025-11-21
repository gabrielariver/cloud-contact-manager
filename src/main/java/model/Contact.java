package model;

/**
 * Represents a single contact in the program.
 * A contact has a name, an email and a phone number.
 */
public class Contact {

    private String name;
    private String email;
    private String phone;

    /**
     * Empty constructor (required by MongoDB and Java)
     */
    public Contact() {
    }

    /**
     * Constructor to create a new Contact object.
     * 
     * @param name  the contact's name
     * @param email the contact's email
     * @param phone the contact's phone number
     */
    public Contact(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // -------- GETTERS --------

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // -------- SETTERS --------

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Returns a readable representation of the contact.
     */
    @Override
    public String toString() {
        return "\nContact{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
