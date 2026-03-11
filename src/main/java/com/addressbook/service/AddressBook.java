package com.addressbook.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.addressbook.model.Contact;

public class AddressBook {
	private List<Contact>contactList = new ArrayList<>();
	private String name;

	public AddressBook(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

	public List<Contact> getContactList() {
		return contactList;
	}
	
	public void addContact(Contact contact){
		boolean duplicate = contactList.stream().anyMatch(c -> c.getFirstName().equalsIgnoreCase(contact.getFirstName()) && c.getLastName().equalsIgnoreCase(contact.getLastName()));
		if(duplicate) {
			System.out.println("Contact already exits.");
			return;
		}	
		else
		contactList.add(contact);
	}

	public void updateContactByName(String name) {
		for(int i=0;i<contactList.size();i++) {
			if((contactList.get(i).getFirstName()+" "+contactList.get(i).getLastName()).equals(name)) {
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter Address:");
	            String address = sc.nextLine();

	            System.out.println("Enter City:");
	            String city = sc.nextLine();

	            System.out.println("Enter State:");
	            String state = sc.nextLine();

	            System.out.println("Enter Zip:");
	            String zip = sc.nextLine();

	            System.out.println("Enter Phone:");
	            String phone = sc.nextLine();

	            System.out.println("Enter Email:");
	            String email = sc.nextLine();
	            
	            Contact updateContact = contactList.get(i);
	            updateContact.setAddress(address);
	            updateContact.setCity(city);
	            updateContact.setState(state);
	            updateContact.setEmail(email);
	            updateContact.setPhoneNumber(phone);
	            updateContact.setZip(zip);
	            
				System.out.println("Contact updated Successfully");
				return ;
			}
		}
	System.out.println("Contact not found");
	}
	

	public void deleteContactByName(String name) {
		for(int i=0; i< contactList.size(); i++) {
			if((contactList.get(i).getFirstName()+" "+contactList.get(i).getLastName()).equals(name)) {
				contactList.remove(i);
				System.out.println("Contact deleted Successfully");
				return;
			}
		}
		System.out.println("Contact not found");
	}
	
	public void sortContactsByName() {

	    if(contactList.isEmpty()) {
	        System.out.println("No contacts available.");
	        return;
	    }

	    contactList.stream()
	            .sorted((c1, c2) -> (c1.getFirstName() + c1.getLastName())
	                    .compareToIgnoreCase(c2.getFirstName() + c2.getLastName()))
	            .forEach(System.out::println);
	}
	
	public void sortByCity() {
	    if(contactList.isEmpty()) {
	        System.out.println("No contacts available.");
	        return;
	    }

	    contactList.stream()
	            .sorted((c1,c2) -> c1.getCity().compareToIgnoreCase(c2.getCity()))
	            .forEach(System.out::println);
	}
	
	public void sortByState() {
	    if(contactList.isEmpty()) {
	        System.out.println("No contacts available.");
	        return;
	    }

	    contactList.stream()
	            .sorted((c1,c2) -> c1.getState().compareToIgnoreCase(c2.getState()))
	            .forEach(System.out::println);
	}
	
	public void sortByZip() {
	    if(contactList.isEmpty()) {
	        System.out.println("No contacts available.");
	        return;
	    }

	    contactList.stream()
	            .sorted((c1,c2) -> c1.getZip().compareTo(c2.getZip()))
	            .forEach(System.out::println);
	}
	
	public void displayContacts() {
		for(Contact contact : contactList) {
			System.out.println(contact);
		}
	}
}
