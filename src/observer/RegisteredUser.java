package de.haw.hamburg.sel.lab2_search;

public class RegisteredUser {
    private String username;

    public RegisteredUser(String username) {
        this.username = username;
    }
    public void search(SearchInputHandler handler, String text) {
        System.out.println("User [" + username + "] is typing: " + text);
        handler.newSearchInput(text);
    }
}