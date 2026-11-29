package de.haw.hamburg.sel.lab2_search;

public interface Subject {

    void registerObserver(SearchObserver o);

    void removeObserver(SearchObserver o);
    void notifyObservers();
}