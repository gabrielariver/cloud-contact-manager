package model;

/**
 * Represents a note associated with a contact.
 */
public class Note {

    private String contactName;
    private String note;
    private String date;

    public Note() {
    }

    public Note(String contactName, String note, String date) {
        this.contactName = contactName;
        this.note = note;
        this.date = date;
    }

    public String getContactName() {
        return contactName;
    }

    public String getNote() {
        return note;
    }

    public String getDate() {
        return date;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
