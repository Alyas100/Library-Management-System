package library;

public abstract class User {
    protected String name;
    protected String username;
    protected String password;

    public User(String name, String username, String password) {
        this.name = name;
        this.username = username;
        this.password = password;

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
