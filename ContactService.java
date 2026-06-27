package contactservice;
import java.util.ArrayList;

public class ContactService {
    private ArrayList<Contact> contacts;

    // Constructor
    public ContactService() {
        contacts = new ArrayList<Contact>();
    }

    // Add a contact only if the contact ID is unique
    public boolean addContact(Contact contact) {

        for (Contact currentContact : contacts) {

            // If the ID already exists, do not add the contact
            if (currentContact.getContactId().equals(contact.getContactId())) {
                return false;
            }
        }

        contacts.add(contact);
        return true;
    }

    // Delete a contact using the contact ID
    public boolean deleteContact(String contactId) {

        for (Contact currentContact : contacts) {

            if (currentContact.getContactId().equals(contactId)) {
                contacts.remove(currentContact);
                return true;
            }
        }

        return false;
    }

    // Update first name by contact ID
    public boolean updateFirstName(String contactId, String firstName) {

        for (Contact currentContact : contacts) {

            if (currentContact.getContactId().equals(contactId)) {
                currentContact.setFirstName(firstName);
                return true;
            }
        }

        return false;
    }

    // Update last name by contact ID
    public boolean updateLastName(String contactId, String lastName) {

        for (Contact currentContact : contacts) {

            if (currentContact.getContactId().equals(contactId)) {
                currentContact.setLastName(lastName);
                return true;
            }
        }

        return false;
    }

    // Update phone number by contact ID
    public boolean updatePhone(String contactId, String phone) {

        for (Contact currentContact : contacts) {

            if (currentContact.getContactId().equals(contactId)) {
                currentContact.setPhone(phone);
                return true;
                
                
            }
        }

        return false;
    }

    // Update address by contact ID
    public boolean updateAddress(String contactId, String address) {

        for (Contact currentContact : contacts) {

            if (currentContact.getContactId().equals(contactId)) {
                currentContact.setAddress(address);
                return true;
            }
        }

        return false;
    }

    // This helps us test that a contact exists
	    public Contact getContact(String contactId) {

	        for (Contact currentContact : contacts) {

	            if (currentContact.getContactId().equals(contactId)) {
	            	 return currentContact;
	            }
	        }

	        return null;
	    }
	

}
