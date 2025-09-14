package com.jsp.hibernate.Hibernate_OneToOne;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Aadhar {
	@Id
	private int aasharId;
	private long aadharNo;
	
	@OneToOne(mappedBy = "aadhar")
	private Person person;
	
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	public int getAasharId() {
		return aasharId;
	}
	public void setAasharId(int aasharId) {
		this.aasharId = aasharId;
	}
	public long getAadharNo() {
		return aadharNo;
	}
	public void setAadharNo(long aadharNo) {
		this.aadharNo = aadharNo;
	}
	
	
}
