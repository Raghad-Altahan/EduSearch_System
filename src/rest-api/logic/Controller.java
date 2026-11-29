package logic;

import java.util.ArrayList;
import java.util.List;

public class Controller {

    private static Controller instance = new Controller();

    private List<String> users = new ArrayList<>();
    private String crawlerStatus = "STOPPED";

    private Controller() {
        // private constructor for singleton
    }

    public static Controller getInstance() {
        return instance;
    }

    public List<String> getUsers() {
        return users;
    }

    public void createUser(String user) {
        users.add(user);
    }

    public String getCrawlerStatus() {
        return crawlerStatus;
    }

    public void controlCrawler(String command) {
        crawlerStatus = command;
    }
}
