package contactservice;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {
	@Test
    void testContactCreated() {
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Smith", "1234567890", "123 Main St");
        });
    }

    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Johnathanxx", "Smith", "1234567890", "123 Main St");
        });
    }

    @Test
    void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () -> {
        	
            new Contact("12345", "John", "Smith", "12345", "123 Main St");
        });
    }

    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
        	
        	
            new Contact("12345", "John", "Smith", "1234567890", "123 Main Street That Is Too Long");
        });
    }
    
    @Test
    void testContactIdNull() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact(null, "John", "Smith", "1234567890", "123 Main St");
    		
    	});
    }
    
    @Test
    void testFirstNameNull() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("12345", null, "Smith", "1234567890", "123 Main St");
    	});
    
    }
    
    @Test
    void TestLastNameNull() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("12345", "John", null, "1234567890", "123 Main St");
    		
    	});
   
    
    }
    
    @Test
    void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith", null, "123 Main St");
        });
    }
    
    @Test
    void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith", "1234567890", null);
        });
    }
    
    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smithhhhhhhh", "1234567890", "123 Main St");
        });
    }
    
    // Validate if number is to long. 
    @Test
    void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith", "12345678901", "123 Main St");
        });
    }
    
    // Invalid characters in phone number verification. 
    @Test
    void testPhoneContainsLetters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith", "12345abcde", "123 Main St");
        });
    }
    
    // First name length verification 
    @Test
    void testSetFirstNameTooLong() {
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("Johnathanxx");
        });
    }
    
    // Last name verification
    @Test
    void testSetLastNameTooLong() {
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("Smithhhhhhhh");
        });
    }
    
    //Verify updates follow constructor
    @Test
    void testSetPhoneInvalid() {
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("12345abcde");
        });
    }

    @Test
    void testSetAddressTooLong() {
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main St");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("123 Main Street That Is Too Long");
        });
    }
    
 // Verify empty contact ID is rejected.
    @Test
    void testContactIdEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("", "John", "Smith", "1234567890", "123 Main St");
        });
    }
    
 // Verify empty first name is rejected.
    @Test
    void testFirstNameEmpty() {
    	
    	
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "", "Smith", "1234567890", "123 Main St");
        });
    }
    
 // Verify empty last name is rejected.
    @Test
    void testLastNameEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "", "1234567890", "123 Main St");
        });
    }

}
