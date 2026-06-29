package contact;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    private ContactService service;
    private Contact sampleContact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        sampleContact = new Contact("123", "John", "Doe", "5551234567", "123 Main St");
    }

    // AddContact

    @Test
    void testAddContactSuccess() {
        service.addContact(sampleContact);
        assertEquals(sampleContact, service.getContactById("123"));
    }

    @Test
    void testAddDuplicateContactThrows() {
        service.addContact(sampleContact);
        Contact duplicate = new Contact("123", "Jane", "Smith", "9876543210", "456 Elm St");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
    }

    @Test
    void testAddNullContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // DeleteContact
    @Test
    void testDeleteContactSuccess() {
        service.addContact(sampleContact);
        service.deleteContact("123");
        assertNull(service.getContactById("123"));
    }

    @Test
    void testDeleteNonExistentContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    // UpdateFirstName
    @Test
    void testUpdateFirstNameSuccess() {
        service.addContact(sampleContact);
        service.updateFirstName("123", "Jane");
        assertEquals("Jane", service.getContactById("123").getFirstName());
    }

    @Test
    void testUpdateFirstNameNull() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("123", null));
    }

    @Test
    void testUpdateFirstNameTooLong() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("123", "JohnJohnJohn"));
    }

    // UpdateLastName

    @Test
    void testUpdateLastNameSuccess() {
        service.addContact(sampleContact);
        service.updateLastName("123", "Smith");
        assertEquals("Smith", service.getContactById("123").getLastName());
    }

    @Test
    void testUpdateLastNameNull() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updateLastName("123", null));
    }

    @Test
    void testUpdateLastNameTooLong() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updateLastName("123", "DoeDoeDoeDoeDoe"));
    }

    // UpdatePhone
    @Test
    void testUpdatePhoneSuccess() {
        service.addContact(sampleContact);
        service.updatePhone("123", "9876543210");
        assertEquals("9876543210", service.getContactById("123").getPhone());
    }

    @Test
    void testUpdatePhoneNull() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updatePhone("123", null));
    }

    @Test
    void testUpdatePhoneInvalid() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updatePhone("123", "abc1234567"));
    }

    // UpdateAddress
    @Test
    void testUpdateAddressSuccess() {
        service.addContact(sampleContact);
        service.updateAddress("123", "456 Elm St");
        assertEquals("456 Elm St", service.getContactById("123").getAddress());
    }

    @Test
    void testUpdateAddressNull() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updateAddress("123", null));
    }

    @Test
    void testUpdateAddressTooLong() {
        service.addContact(sampleContact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updateAddress("123", "123 Main Street Springfield USA Extra"));
    }
}