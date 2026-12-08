abstract class User {
    protected String name, Password;

    public User(String name, String Password) {
        this.name = name;
        this.Password = Password;
    }

    // Getter ditambahkan supaya DataStore bisa mencocokkan login
    public String getName() {
        return name;
    }

    public String getPassword() {
        return Password;
    }

    public abstract String getRole();
}
