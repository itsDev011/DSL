package first;
import java.rmi.*;

public class AddServer {

    public static void main(String args[]) {

        try {

            AddServerImpl addObj = new AddServerImpl();

            Naming.rebind("AddServer", addObj);

            System.out.println("Server Started...");
        }

        catch (Exception e) {

            System.out.println("Server Error: " + e);
        }
    }
}