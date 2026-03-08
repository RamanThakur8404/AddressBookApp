package com.addressbook.service;

import java.util.HashMap;

public class AddressBookSystem {
	private HashMap<String,AddressBook>addressBookMap = new HashMap<>();
	
	public AddressBook getOrCreateAddressBook(String bookName) {
		AddressBook book = addressBookMap.get(bookName);
		if(book != null) {
			System.out.println("Opening existing Address Book.");
			return book;
		}
		else {
			book = new AddressBook(bookName);
			addressBookMap.put(bookName, book);
			System.out.println("Address Book Added Successfully");
			return book;
		}
	}
	
	public void displayAddressBooks() {
		if(addressBookMap.isEmpty()) {
			System.out.println("No Address Book available.");
		}
		for(String name : addressBookMap.keySet()) {
			System.out.println(name);
			AddressBook book = addressBookMap.get(name);
	        book.displayContacts();
		}
	}

}
