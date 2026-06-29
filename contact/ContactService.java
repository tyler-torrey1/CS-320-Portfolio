package contact;

import java.util.Map;
import java.util.HashMap;

public class ContactService {
	private Map<String, Contact> contacts = new HashMap<>();
	
	public Contact getContactById(String contactId) {
		return contacts.get(contactId);
	}
	public Contact addContact(Contact contact) {
		if (contact == null) {
			throw new IllegalArgumentException("Contact must not be null.");
		}
		if (contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Contact with id " + contact.getContactId() + " already exists.");
		}
		contacts.put(contact.getContactId(), contact);
		return contact;
	}
	
	public void deleteContact(String contactId) {
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("No contact found with id " + contactId);
		}
		contacts.remove(contactId);
	}
	
	public void updateFirstName(String contactId, String firstName) {
		getContactOrThrow(contactId).setFirstName(firstName);
	}
	public void updateLastName(String contactId, String lastName) {
		getContactOrThrow(contactId).setLastName(lastName);
	}
	public void updatePhone(String contactId, String phone) {
		getContactOrThrow(contactId).setPhone(phone);
	}
	public void updateAddress(String contactId, String address) {
		getContactOrThrow(contactId).setAddress(address);
	}
	
	private Contact getContactOrThrow(String contactId) {
		Contact contact = contacts.get(contactId);
		if (contact == null) {
			throw new IllegalArgumentException("No contact found with id" + contactId);
		}
		return contact;
	}
}
