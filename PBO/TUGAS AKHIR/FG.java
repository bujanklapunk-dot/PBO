public class FG extends User {
    public FG(String name, String Password) {
        super(name, Password);
    }

    @Override
    public String getRole() {
        return "FG";
    }
}
