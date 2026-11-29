/*This class is created to demonstrate the implementation of the design pattern "singleton"
 *Only a snippet of code is written here
 * */
public class queryProcessor {
	
	//..

    // path each processor 
    private final String indexPath;

    // only one global instance is used 
    private final singletonIndexDatabase indexDB;

    public queryProcessor(String name, String indexPath) {
        this.indexPath = indexPath;
        this.indexDB = singletonIndexDatabase.getInstance(indexPath);
        
        //for testing
        System.out.println("[queryProcessor " + name + "] created");
        indexDB.printInfo("queryProcessor " + name);
    }

    // dummy method to simulate a query and print the DB state
    public void processQuery(String name, String query) {
        System.out.println("[queryProcessor " + name + "] processing query: " + query);
        indexDB.printInfo("processQuery(" + name + ")");
        // here you would call indexDB.search(query);
    }

    // simple test / entry point
    public static void main(String[] args) {
        
    	// first processor "decides" the indexPath
        queryProcessor qp1 = new queryProcessor("QP1", "../search/index/..");

        // second processor tries to use a different path -> singleton ignores it
        queryProcessor qp2 = new queryProcessor("QP2", "/some/other/path");

        // test methods
        qp1.processQuery("QP1", "hello world");
        qp2.processQuery("QP2", "design patterns");

        
    }
	
	 //.. 
	 
}
