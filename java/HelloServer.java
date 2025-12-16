import HelloModule.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;

public class HelloServer {
    public static void main(String[] args) throws Exception {
        ORB orb = ORB.init(args, null);

        POA rootPoa = POAHelper.narrow(
                orb.resolve_initial_references("RootPOA"));
        rootPoa.the_POAManager().activate();

        HelloImpl hello = new HelloImpl();

        org.omg.CORBA.Object ref = rootPoa.servant_to_reference(hello);
        Hello href = HelloHelper.narrow(ref);

        System.out.println(orb.object_to_string(href));
        orb.run();
    }
}