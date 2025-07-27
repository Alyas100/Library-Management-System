package library;

public class Admin extends User{
    public Admin(String name, String username, String password) {
        super(name, username,password);
    }

    @Override
    public String getRole() {
        return "admin";
    }

    // add admin only method belows:

    public void addBook() {
        System.out.println("Admin added a book!");
    }
}
