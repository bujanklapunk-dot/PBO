import java.util.Date;
public class OverloadingConstructor {
    int id;
    String username;
    int level;
    Date lastLogin;

    public OverloadingConstructor() {
    }

    public OverloadingConstructor(int id, String username, int level, Date lastLogin) {
        this.id = id;
        this.username = username;
        this.level = level;
        this.lastLogin = lastLogin;
    }

    public static void main(String[] args) {
        OverloadingConstructor user1 = new OverloadingConstructor();
        OverloadingConstructor user2 = new OverloadingConstructor(1, "user2", 2, new Date());

        System.out.println("User 1: " + user1.username);
        System.out.println("User 2: " + user2.username);
    }
}
