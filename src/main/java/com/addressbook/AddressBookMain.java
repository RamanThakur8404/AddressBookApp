package com.addressbook;

import java.util.Scanner;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBook;

public class AddressBookMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AddressBook addressBook = new AddressBook();
		String choice="";
		do{
        	
            System.out.println("Enter First Name:");
            String firstName = sc.nextLine();

            System.out.println("Enter Last Name:");
            String lastName = sc.nextLine();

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

            Contact contact = new Contact(firstName, lastName, address, city, state, zip, phone, email);

            addressBook.addContact(contact);
        
            System.out.println("Do you want to add another contact ? (Yes/No):");
            choice = sc.nextLine();
		}while(choice.equalsIgnoreCase("yes"));

        System.out.println("\nContacts in Address Book:");
        addressBook.displayContacts();
        
        System.out.println("Enter the full name of contact that you want to update: ");
        String contactNameUpdate = sc.nextLine();
        
        addressBook.updateContactByName(contactNameUpdate);
        
        System.out.println("\nEnter the full name of contact you want to delete:");
        String nameToDelete = sc.nextLine();

        addressBook.deleteContactByName(nameToDelete);

      
        System.out.println("\nContacts in Address Book:");
        addressBook.displayContacts();
        
        sc.close();
	}
}
