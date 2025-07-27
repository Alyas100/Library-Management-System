package library;

public abstract class User {
    protected String name;
    protected String username;
    protected String password;

    public User(String name, String password, String username) {
        this.name = name;
        this.password = password;
        this.username = username;
    }

    public String getName() {
        return password;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    // either for "admin" or "member"
    public abstract String getRole();
}
