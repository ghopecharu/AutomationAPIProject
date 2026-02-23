package com.ContactList.Pojos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ContactResponse {
	
	    private String _id;
	    private String firstName;
	    private String phone;
	    private String email;

	    public String get_id() { return _id; }
	    public void set_id(String _id) { this._id = _id; }

	    public String getFirstName() { return firstName; }
	    public void setFirstName(String firstName) { this.firstName = firstName; }

	    public String getPhone() { return phone; }
	    public void setPhone(String phone) { this.phone = phone; }
	    
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
	}