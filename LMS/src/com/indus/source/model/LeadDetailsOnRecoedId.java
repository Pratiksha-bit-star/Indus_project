package com.indus.source.model;

public class LeadDetailsOnRecoedId {
	
	    private String record_id;
		private String client_name;
		private String email;
		private String contact_No;
		private String age;
		private String city;
		private String gender;
		private String firstName;
		private String middleName;
		private String lastName;
		
		public String getRecord_id() {
			return record_id;
		}

		public void setRecord_id(String record_id) {
			this.record_id = record_id;
		}

		
		public String getClient_name() {
			return client_name;
		}

		public void setClient_name(String client_name) {
			this.client_name = client_name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getContact_No() {
			return contact_No;
		}

		public void setContact_No(String contact_No) {
			this.contact_No = contact_No;
		}

		public String getAge() {
			return age;
		}

		public void setAge(String age) {
			this.age = age;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public String getGender() {
			return gender;
		}

		public void setGender(String gender) {
			this.gender = gender;
		}

		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}

		public String getMiddleName() {
			return middleName;
		}

		public void setMiddleName(String middleName) {
			this.middleName = middleName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
		}

		@Override
		public String toString() {
			return "LeadDetailsOnRecoedId [record_id=" + record_id + ", client_name=" + client_name + ", email=" + email
					+ ", contact_No=" + contact_No + ", age=" + age + ", city=" + city + ", gender=" + gender
					+ ", firstName=" + firstName + ", middleName=" + middleName + ", lastName=" + lastName + "]";
		}

		
		
}