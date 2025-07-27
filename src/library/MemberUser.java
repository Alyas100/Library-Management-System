package library;

public class MemberUser extends User{
    public MemberUser(String name, String username, String password) {
        super(name, username,password);
    }

    @Override
    public String getRole() {
        return "member";
    }

    // do member stuff below here:

    public void borrowBook() {
        System.out.println("Member borrowed a book!");
    }


}
