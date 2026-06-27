package contactservice;

public class Contact {
	private final String contactId;
	private String firstName; 
	private String lastName; 
	private String phone; 
	private String address; 
	
	//Constructor 
	public Contact(String contactId, String firstName, String lastName, String phone, String address){
		
		
		//Validate contact ID
		//Validate first name.
		//The first name cannot be null and cannot be longer than 10 characters.
		//If either condition is violated, stop the program and throw an error.
		if (contactId == null || contactId.isEmpty() || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid contact ID");
		}
		
		//Validate first name
		if (firstName == null || firstName.isEmpty() || firstName.length() > 10 ) {
			throw new IllegalArgumentException("Invalid first name");
		}
		
		//Validate last name
		if (lastName == null || lastName.isEmpty() || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name");
			
		}
		
		//Validate phone number
		if (phone == null || phone.isEmpty() || phone.length() != 10 || !phone.matches("\\d+") ) {
			throw new IllegalArgumentException("Invalid phone number");
		}
		
		//validate address
		if (address == null || address.isEmpty() || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}
		
		this.contactId = contactId;
		this.firstName = firstName; 
		this.lastName = lastName; 
		this.phone = phone; 
		this.address = address; 
	}
	
	// Getters:
	
	//Get contact ID
	public String getContactId() {
		return contactId;
	}
	
	//Get first name
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName; 
	}
	
	public String getPhone() {
		return phone;
	}
	
	public String getAddress() {
		return address;
	}
	
	//Setters to update object fields
	//Update first name
	public void setFirstName(String firstName) {
		
		//Validate user input
		if (firstName == null || address.isEmpty() ||firstName.length() > 10 ) {
			throw new IllegalArgumentException("Invalid first name");
		}
		
		this.firstName = firstName;
	}
	
	//Update last name
	public void setLastName(String lastName) {
		
		if (lastName == null || address.isEmpty() ||lastName.length() > 10 ) {
			throw new IllegalArgumentException("Invalid last name");
		}
		
		this.lastName = lastName;
	}
	
	//Update phone number
	public void setPhone(String phone) {
		
		if (phone == null || address.isEmpty() || phone.length() != 10 || !phone.matches("\\d{10}") ) {
			throw new IllegalArgumentException("Invalid phone number");
		}
		
		this.phone = phone;
		
	}
	
	//Update address
	public void setAddress(String address) {
		
	
		if (address == null || address.isEmpty() || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}
		
		this.address = address;
	}
		
	

}
