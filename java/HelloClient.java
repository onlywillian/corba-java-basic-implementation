import HelloModule.*;
import org.omg.CORBA.*;

public class HelloClient {
    public static void main(String[] args) {
        ORB orb = ORB.init(args, null);

        String ior = args[0];
        org.omg.CORBA.Object obj = orb.string_to_object(ior);

        Hello hello = HelloHelper.narrow(obj);

        System.out.println(hello.sayHello());
    }
}
