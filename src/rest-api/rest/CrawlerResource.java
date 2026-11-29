package rest;

import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import logic.Controller;

@Path("/crawler")
public class CrawlerResource {

    private Controller controller = Controller.getInstance();

    @GET
    @Path("/status")
    @Produces(MediaType.TEXT_PLAIN)
    public String getStatus() {
        return controller.getCrawlerStatus();
    }

    @PUT
    @Path("/control")
    @Consumes(MediaType.TEXT_PLAIN)
    public void controlCrawler(String command) {
        controller.controlCrawler(command);
    }
}
