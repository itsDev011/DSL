package corba;
import CalcApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;

public class Server {
    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            POA rootpoa = POAHelper.narrow(
                orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            CalculatorImpl obj = new CalculatorImpl();
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(obj);
            Calculator href = CalculatorHelper.narrow(ref);

            org.omg.CORBA.Object objRef =
                orb.resolve_initial_references("NameService");
            NamingContextExt ncRef =
                NamingContextExtHelper.narrow(objRef);

            ncRef.rebind(ncRef.to_name("ABC"), href);

            System.out.println("Server ready...");
            orb.run();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}



//this assignemnt requires the java version 8 to run. 
//steps to run this code
//store Calculatoe.idl inside the src
//run command idlj -fall Calculator.idl (/assign/src)
//this will create new .java filese which will be getting used in the project
//may inside libraries error may create 
//properties->java compiler->error warning->type "Forbidden"->change to Warnig

//now again inside the src, run command : tnameserv -ORBInitialPort 1050
//then run server and client as :
//go to run config->Server->Argumment->Type "-ORBInitialPort 1050"
//go to run config->Server->Argumment->Type "-ORBInitialPort 1050"

