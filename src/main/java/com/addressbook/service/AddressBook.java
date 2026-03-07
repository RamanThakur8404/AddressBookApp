package com.addressbook.service;

import java.util.ArrayList;
import java.util.List;

import com.addressbook.model.Contact;

public class AddressBook {
	private List<Contact>contactList = new ArrayList<>();
	
	public void addContact(Contact contact){
		contactList.add(contact);
	}
	
	public void displayContacts() {
		for(Contact contact : contactList) {
			System.out.println(contact);
		}
	}
}
