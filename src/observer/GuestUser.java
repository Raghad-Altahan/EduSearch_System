package de.haw.hamburg.sel.lab2_search;

public class GuestUser {

    public void search(SearchInputHandler handler, String text) {
        System.out.println("Guest is typing: " + text);
        handler.newSearchInput(text);
    }
}