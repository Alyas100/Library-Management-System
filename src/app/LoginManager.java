package app;

import lib.Admin;
import lib.MemberUser;
import lib.User;

import java.util.ArrayList;

public class LoginManager{

    private ArrayList<User> users;

    public LoginManager() {
        users = new ArrayList<>();

        // add dummy users
        users.add(new MemberUser("Alice", "a", "b"));
        users.add(new MemberUser("Bob", "bob321", "qwerty"));
        users.add(new Admin("AdminUser", "admin", "admin123"));

    }


    public User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user; // login success
            }
        }
        return null; // login failed
    }


}
