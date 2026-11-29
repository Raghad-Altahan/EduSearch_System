package de.haw.hamburg.sel.lab2_search;

public class QueryProcessor implements SearchObserver {

    @Override
    public void update(String searchString) {
        System.out.println("QueryProcessor received update: " + searchString);
        extractKeywords(searchString);
    }

    public void extractKeywords(String text) {
        
        System.out.println("   -> Extracting keywords from: " + text);
        
        System.out.println("   -> Searching database...");
        System.out.println("   -> Results found.\n");
    }
}