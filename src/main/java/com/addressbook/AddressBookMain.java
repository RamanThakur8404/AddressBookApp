package com.addressbook;

import java.util.Scanner;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBook;
import com.addressbook.service.AddressBookSystem;

public class AddressBookMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		AddressBookSystem system = new AddressBookSystem();
		AddressBook addressBook = null;
		
		do{     
			System.out.println("Current AddressBook: " + (addressBook == null ? "None" : addressBook.getName()));
			
			 	System.out.println("\n1 Add Contact");
			    System.out.println("2 Update Contact");
			    System.out.println("3 Delete Contact");
			    System.out.println("4 Switch AddressBook");
			    System.out.println("5 Display AddressBooks");
			    System.out.println("6.Search Person by City");
			    System.out.println("7.Search Person by State");			    
			    System.out.println("8.View Person by City");
			    System.out.println("9.View Person by State");
			    System.out.println("10.Count Contacts by City");
			    System.out.println("11.Count Contacts by State");
			    System.out.println("12.Sort Contacts by Name");
			    System.out.println("13. Sort by City");
			    System.out.println("14. Sort by State");
			    System.out.println("15. Sort by Zip");
			    System.out.println("16. Write Contacts to File");
			    System.out.println("17. Read Contacts from File");
			    System.out.println("18. Write Contacts to CSV");
			    System.out.println("19. Read Contacts from CSV");
			    System.out.println("20.Exit");

			    System.out.println("Enter your choice:");
			    int option = Integer.parseInt(sc.nextLine());
			    
			    switch(option) {
			    
			    case 1: 
					System.out.println("Enter the address book name: ");
					String addressBookName = sc.nextLine();
					addressBook = system.getOrCreateAddressBook(addressBookName);
					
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
		            break;
		        
			    
			    case 2:
			    	if (addressBook == null) {
                        System.out.println("Select AddressBook first.");
                        break;
                    }
			    	
			    	System.out.println("Enter the full name of contact that you want to update: ");
			        String contactNameUpdate = sc.nextLine();
			        
			        addressBook.updateContactByName(contactNameUpdate);
			        break;
			        
			    case 3:
			    	if (addressBook == null) {
                        System.out.println("Select AddressBook first.");
                        break;
                    }
			    	
			    	System.out.println("\nEnter the full name of contact you want to delete:");
			        String nameToDelete = sc.nextLine();

			        addressBook.deleteContactByName(nameToDelete);
			        break;
			        
			    case 4:
			    	System.out.println("Enter the AddressBook Name to switch");
			    	String newBook = sc.nextLine();
			    	
			    	addressBook = system.getOrCreateAddressBook(newBook);
			    	break;
			   
			    case 5:
			    	System.out.println("Available AddressBooks: ");
			    	system.displayAddressBooks();
			    	break;
			    	
			    case 6:
			    	 if (!system.hasContacts()) {
	                        System.out.println("No contacts available.");
	                        break;
	                    }
			    	 
			    	System.out.println("Enter the city name: ");
			    	String searchCity = sc.nextLine();
			    	system.searchPersonByCity(searchCity);
			    	break;
			    	
			    case 7:
			    	 if (!system.hasContacts()) {
	                        System.out.println("No contacts available.");
	                        break;
	                    }
			    	 
			    	System.out.println("Enter the state name: ");
			    	String searchState = sc.nextLine();
			    	system.searchPersonByState(searchState);
			    	break;
			    	
			    case 8:

			        system.generateCityStateDictionary();

			        System.out.println("Enter city:");
			        String viewCity = sc.nextLine();

			        system.viewPersonsByCity(viewCity);

			        break;

			    case 9:
			        system.generateCityStateDictionary();

			        System.out.println("Enter state:");
			        String viewState = sc.nextLine();

			        system.viewPersonsByState(viewState);

			        break; 
			        
			    case 10:
			    	if (!system.hasContacts()) {
			            System.out.println("No contacts available.");
			            break;
			        }

			        system.countByCity();
			        break;
			        
			    case 11:
			    	if (!system.hasContacts()) {
			            System.out.println("No contacts available.");
			            break;
			        }

			        system.countByState();
			    	
			    case 12:
			    	  if(addressBook == null) {
			    	        System.out.println("Select AddressBook first.");
			    	        break;
			    	    }

			    	    addressBook.sortContactsByName();
			    	    break;
			    	
			    case 13:
			    	if(addressBook == null){
			            System.out.println("Select AddressBook first.");
			            break;
			        }

			        addressBook.sortByCity();
			        break;

			    	
			    case 14:
			    	if(addressBook == null){
			            System.out.println("Select AddressBook first.");
			            break;
			        }

			        addressBook.sortByState();
			        break;
			    	
			    case 15:
			    	if(addressBook == null){
			            System.out.println("Select AddressBook first.");
			            break;
			        }

			        addressBook.sortByZip();
			        break;
			    	
			    case 16:
			    	 if(addressBook == null){
			    	        System.out.println("Select AddressBook first.");
			    	        break;
			    	    }

			    	    addressBook.writeContactsToFile();
			    	    break;
			    	
			    case 17:
			    	 addressBook.readContactsFromFile();
			    	 break;
			    	 
			    case 18:
			    	 if(addressBook == null){
			    	        System.out.println("Select AddressBook first.");
			    	        break;
			    	    }

			    	    addressBook.writeContactsToCSV();
			    	    break;
			    	
			    case 19:
			    	 addressBook.readContactsFromCSV();
			    	 break;
			    	
			    case 20:
			    	System.out.println("Exit");
			    	sc.close();
			    	return;
			    	
			    default:
			    	System.out.println("Invalid choice");
			    }
		}while(true);
	}
}
