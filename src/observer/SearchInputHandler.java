package de.haw.hamburg.sel.lab2_search;

import java.util.ArrayList;
import java.util.List;

public class SearchInputHandler implements Subject {

    private List<SearchObserver> observers;

    private String searchString;

    public SearchInputHandler() {
        observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(SearchObserver o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(SearchObserver o) {
        int i = observers.indexOf(o);
        if (i >= 0) {
            observers.remove(i);
        }
    }

    @Override
    public void notifyObservers() {
        for (SearchObserver observer : observers) {
            observer.update(searchString);
        }
    }

    public void searchStringChanged() {
        notifyObservers();
    }

    public void newSearchInput(String input) {
        this.searchString = input;
        searchStringChanged();
    }

    public String getSearchString() {
        return searchString;
    }
}