package de.haw.hamburg.sel.lab2_search;

// demo class to showcase the observer pattern in action
public class DemoSearch {

    public static void main(String[] args) {
        //creating the subjwct
        SearchInputHandler inputHandler = new SearchInputHandler();

        //creating the observer
        QueryProcessor processor = new QueryProcessor();

        //registering the observer with the subject
        inputHandler.registerObserver(processor);

        //creating users
        RegisteredUser alice = new RegisteredUser("Alice");
        GuestUser guest = new GuestUser();

        System.out.println("--- Starting Search Engine Demo ---\n");

        //users entering text
        alice.search(inputHandler, "Apple");

        guest.search(inputHandler, "Software engineering");

        //removing the observer to show dynamic behavior
        System.out.println("--- Removing QueryProcessor from observers ---\n");
        inputHandler.removeObserver(processor);

        //trying to search again with a real query
        alice.search(inputHandler, "Christmas markets");

        System.out.println("(notice: no response from queryprocessor above because it was removed)");
    }
}