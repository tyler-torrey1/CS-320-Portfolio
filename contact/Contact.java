package contact;

public class Contact {
	private final String contactId;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		// contactId shall exist
		// contactId shall not be longer than 10 characters
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Contact ID must be non-null and no longer than 10 characters.");
		}
		// firstName shall exist
		// firstName shall not be longer than 10 characters
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("First name must be non-null and no longer than 10 characters.");
		}
		// lastName shall exist
		// lastName shall not be longer than 10 characters
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Last name must be non-null and no longer than 10 characters.");
		}
		// phone shall exist
		// phone shall be exactly 10 digits
		if (phone == null || !phone.matches("\\d{10}")) {
			throw new IllegalArgumentException("Phone must be non-null and exactly 10 numbers.");
		}
		// address shall exist
		// address shall not be longer than 30 characters
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Address must be non-null and no longer than 30 characters.");
		}
		
		this.contactId = contactId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	// Getters
	public String getContactId() { return this.contactId; }
	public String getFirstName() { return this.firstName; }
	public String getLastName() { return this.lastName; }
	public String getPhone() { return this.phone; }
	public String getAddress() { return this.address; }

	// Setters
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("firstName must be non-null and no longer than 10 characters.");
		}
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("lastName must be non-null and no longer than 10 characters.");
		}
		this.lastName = lastName;
	}
	public void setPhone(String phone) {
		if (phone == null || !phone.matches("\\d{10}")) {
			throw new IllegalArgumentException("phone must be non-null and exactly 10 numbers.");
		}
		this.phone = phone;
	}
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("address must be non-null and no longer than 30 characters.");
		}
		this.address = address;
	}
}
