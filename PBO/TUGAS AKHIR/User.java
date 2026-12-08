abstract class User {
    protected String name, Password;
    public User(String name, String Password){
        this.name = name;
        this.Password = Password;
    }

    public abstract String getRole();
}