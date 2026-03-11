package com.addressbook.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import com.addressbook.model.Contact;

public class AddressBookSystem {
	private HashMap<String,AddressBook>addressBookMap = new HashMap<>();
	// UC9
	private HashMap<String, List<Contact>> cityMap = new HashMap<>();
	private HashMap<String, List<Contact>> stateMap = new HashMap<>();
	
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
	
	public boolean hasContacts() {

        return addressBookMap.values().stream()
                .anyMatch(book -> !book.getContactList().isEmpty());
    }

	
	public void searchPersonByCity(String city) {
		var results = addressBookMap.entrySet().stream().flatMap(entry -> entry.getValue().getContactList().stream().filter(contact -> contact.getCity().equalsIgnoreCase(city)).map(contact -> contact.getFirstName()+" "+contact.getLastName()+" found in "+ entry.getKey())).toList();
		if(results.isEmpty()) {
			results.forEach(System.out::println);
		}
		else {
			System.out.println("No person found in city: " + city);
		}
	}
	
	public void searchPersonByState(String state) {
		var results = addressBookMap.entrySet().stream().flatMap(entry -> entry.getValue().getContactList().stream().filter(contact -> contact.getState().equalsIgnoreCase(state)).map(contact -> contact.getFirstName()+" "+contact.getLastName()+" found in "+ entry.getKey())).toList();
		if(results.isEmpty()) {
			results.forEach(System.out::println);
		}
		else {
			System.out.println("No person found in state: " + state);
		}
	}
	
	public void generateCityStateDictionary() {
		cityMap.clear();
		stateMap.clear();
		
		addressBookMap.values().forEach(book -> {
			book.getContactList().forEach(contact -> {
				cityMap.computeIfAbsent(contact.getCity(), k -> new ArrayList<>()).add(contact);
				
				stateMap.computeIfAbsent(contact.getState(), k -> new ArrayList<>()).add(contact);
			});
		});
	}
	
	public void viewPersonsByCity(String city) {
        List<Contact> persons = cityMap.get(city);

        if(persons == null || persons.isEmpty()) {
            System.out.println("No persons found in city: " + city);
            return;
        }

        persons.forEach(contact ->
                System.out.println(contact.getFirstName() + " " + contact.getLastName())
        );
    }


    public void viewPersonsByState(String state) {
        List<Contact> persons = stateMap.get(state);

        if(persons == null || persons.isEmpty()) {
            System.out.println("No persons found in state: " + state);
            return;
        }

        persons.forEach(contact ->
                System.out.println(contact.getFirstName() + " " + contact.getLastName())
        );
    }
    
//    UC10
    public void countByCity() {
        var cityCount = addressBookMap.values().stream()
                .flatMap(book -> book.getContactList().stream())
                .collect(Collectors.groupingBy(
                        Contact::getCity,
                        Collectors.counting()
                ));

        cityCount.forEach((city,count) ->
                System.out.println(city + " : " + count));
    }
    
    public void countByState() {
        var stateCount = addressBookMap.values().stream()
                .flatMap(book -> book.getContactList().stream())
                .collect(Collectors.groupingBy(
                        Contact::getState,
                        Collectors.counting()
                ));

        stateCount.forEach((state,count) ->
                System.out.println(state + " : " + count));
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
