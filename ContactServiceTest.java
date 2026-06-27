package contactservice;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
	
	private ContactService service; 
	
	@BeforeEach
	void setUp() {
	    service = new ContactService();
	}
	
	@Test
    void testAddContact() {
        
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        assertTrue(service.addContact(contact));
        assertEquals(contact, service.getContact("12345"));
    }

    @Test
    void testAddDuplicateContact() {
        
        Contact contact1 = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");
        Contact contact2 = new Contact("12345", "Jane", "Jones", "0987654321", "456 Oak St");

        assertTrue(service.addContact(contact1));
        assertFalse(service.addContact(contact2));
    }

    @Test
    void testDeleteContact() {
        
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        service.addContact(contact);

        assertTrue(service.deleteContact("12345"));
        assertNull(service.getContact("12345"));
    }

    @Test
    void testUpdateFirstName() {
        
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        service.addContact(contact);
        service.updateFirstName("12345", "Mike");

        assertEquals("Mike", service.getContact("12345").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        service.addContact(contact);
        
        service.updateLastName("12345", "Jones");

        assertEquals("Jones", service.getContact("12345").getLastName());
    }

    @Test
    void testUpdatePhone() {
    	
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        service.addContact(contact);
        
        service.updatePhone("12345", "0987654321");

        assertEquals("0987654321", service.getContact("12345").getPhone());
    }

    @Test
    void testUpdateAddress() {
    	
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        service.addContact(contact);
        service.updateAddress("12345", "456 Oak St");

        assertEquals("456 Oak St", service.getContact("12345").getAddress());
    }
    
 // Verify service returns false when deleting a contact that does not exist.
    
    @Test
    void testDeleteMissingContact() {
        assertFalse(service.deleteContact("99999"));
    }
    
    @Test
    void testUpdateMissingFirstName() {
        service.updateFirstName("99999", "Mike");

        assertNull(service.getContact("99999"));
    }
    
    @Test
    void testUpdateMissingPhone() {
        service.updatePhone("99999", "0987654321");

        assertNull(service.getContact("99999"));
    }

}
