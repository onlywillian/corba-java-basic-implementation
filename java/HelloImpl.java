import HelloModule.*;

public class HelloImpl extends HelloPOA {
    @Override
    public String sayHello() {
        return "Olá do CORBA!";
    }
}
