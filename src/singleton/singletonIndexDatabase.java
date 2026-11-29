/*Implementation of the design pattern "Singleton" for the indexDatabase
 * 
 * Goal: only one instance of IndexDatabase exists and the queryProcesser 
 * 		and the SystemSettings can globaly access it using a static methode
 * 
 * */


public class singletonIndexDatabase {
	//creating a single instance
	//volatile: ensures that multiple threads will be abel to 
	//			handle the singleton instance correctly
	private static volatile singletonIndexDatabase instance;
	
	//internal state for the index
	private String indexPath;
	
	
	// creating a private constructor - no external new index databases can be added 
	// used to create a singleton based on the class
	// all the attributes are initialised here
	private singletonIndexDatabase(String indexPath) {
		this.indexPath = indexPath;
		
		//for testing
		System.out.println("[singletonIndexDatabase] Constructor called with indexPath = " 
                + indexPath);
	}
	
	
	//creating a global access point to the index database
	 public static singletonIndexDatabase getInstance(String indexPath) {
	
	        if (instance == null) {                   // first check (no lock)
	        										// helps to limit the synchronization to the rare case of constructing a new instance
	            synchronized (singletonIndexDatabase.class) { // to prevent two threads from accesing this at the same time
	            
	                if (instance == null) {           // second check if the same instance is returned every time
	                  instance  = new singletonIndexDatabase(indexPath);//this declaration is done in the beginning
	                }
	            }
	        }
	        return instance;
	    }

	 
	 // helper methods for testing
	 public String getIndexPath() {
	        return indexPath;
	    }

	  public void printInfo(String caller) {
	        System.out.println(
	            "[singletonIndexDatabase] Called from " + caller +
	            " | indexPath = " + indexPath
	        );
	    }
	 
	 
	 
	 
	 // creating the other methods from the UML class diagram
	/*
	 public searchResultList search(String query) {
	        // logic to perform search
	        return null; // replace with real result
	    }
	 
	 public void updateIndex(Page p) {
	        // indexing logic here
	    }
	*/
}
