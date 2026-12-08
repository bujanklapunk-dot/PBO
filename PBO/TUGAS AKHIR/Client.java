public class Client extends User {
    public Client(String name, String Password) {
        super(name, Password);
    }

    @Override
    public String getRole() {
        return "Client";
    }
}
