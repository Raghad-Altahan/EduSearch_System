package rest;

import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import java.util.List;

import logic.Controller;

@Path("/users")
public class UsersResource {

    private Controller controller = Controller.getInstance();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<String> getUsers() {
        return controller.getUsers();
    }

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    public void createUser(String user) {
        controller.createUser(user);
    }
}
