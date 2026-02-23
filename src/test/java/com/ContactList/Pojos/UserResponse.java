package com.ContactList.Pojos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserResponse {


	        private User user;   // 👈 IMPORTANT
	        private String token;
	        private int statuscode;
            private String statusmessage;

	        public User getUser() { return user; }
	        public void setUser(User user) { this.user = user; }

	        public String getToken() { return token; }
	        public void setToken(String token) { this.token = token; }
	        
			public int getStatuscode() {
				return statuscode;
			}
			public void setStatuscode(int statuscode) {
				this.statuscode = statuscode;
			}
			public String getStatusmessage() {
				return statusmessage;
			}
			public void setStatusmessage(String statusmessage) {
				this.statusmessage = statusmessage;
			}
	        
	        
	    }
	    