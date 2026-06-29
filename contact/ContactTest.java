package contact;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {
	  @Test
	  void testValidContactCreation() {
        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
        assertEquals("1234567890", contact.getContactId());
        assertEquals("John",        contact.getFirstName());
        assertEquals("Doe",         contact.getLastName());
        assertEquals("5551234567",  contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
	    }
	  
	  // Contact ID
	  @Test
	    void testContactIdNull() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact(null, "John", "Doe", "5551234567", "123 Main St"));
	    }

	    @Test
	    void testContactIdTooLong() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("12345678901", "John", "Doe", "5551234567", "123 Main St"));
	    }

	    @Test
	    void testContactIdNotUpdatable() {
	        assertThrows(NoSuchMethodException.class, () ->
	            Contact.class.getMethod("setContactId", String.class));
	    }
	    
	    
	    // First name
	    @Test
	    void testFirstNameNull() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", null, "Doe", "5551234567", "123 Main St"));
	    }

	    @Test
	    void testFirstNameTooLong() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", "JohnJohnJohn", "Doe", "5551234567", "123 Main St"));
	    }

	    @Test
	    void testSetFirstNameValid() {
	        Contact contact = new Contact("123", "John", "Doe", "5551234567", "123 Main St");
	        contact.setFirstName("Jane");
	        assertEquals("Jane", contact.getFirstName());
	    }
	    
	    // Last Name
	    @Test
	    void testLastNameNull() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", "John", null, "5551234567", "123 Main St"));
	    }

	    @Test
	    void testLastNameTooLong() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", "John", "DoeDoeDoeDoeDoe", "5551234567", "123 Main St"));
	    }

	    @Test
	    void testSetLastNameValid() {
	        Contact contact = new Contact("123", "John", "Doe", "5551234567", "123 Main St");
	        contact.setLastName("Smith");
	        assertEquals("Smith", contact.getLastName());
	    }
	    
	    // Phone
	    @Test
	    void testPhoneNull() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", "John", "Doe", null, "123 Main St"));
	    }

	    @Test
	    void testPhoneInvalid() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", "John", "Doe", "55512345ab", "123 Main St"));
	    }

	    @Test
	    void testSetPhoneValid() {
	        Contact contact = new Contact("123", "John", "Doe", "5551234567", "123 Main St");
	        contact.setPhone("9876543210");
	        assertEquals("9876543210", contact.getPhone());
	    }
	    
	    // Address
	    @Test
	    void testAddressNull() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", "John", "Doe", "5551234567", null));
	    }

	    @Test
	    void testAddressTooLong() {
	        assertThrows(IllegalArgumentException.class, () ->
	            new Contact("123", "John", "Doe", "5551234567", "123 Main Street Springfield USA Extra"));
	    }

	    @Test
	    void testSetAddressValid() {
	        Contact contact = new Contact("123", "John", "Doe", "5551234567", "123 Main St");
	        contact.setAddress("456 Elm St");
	        assertEquals("456 Elm St", contact.getAddress());
	    }
}
