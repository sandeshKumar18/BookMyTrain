import java.util.HashMap;
import java.util.Map;

public class UserService {
    private Map<String, User> userMap = new HashMap<>();
    private User currUser = null;

    public boolean registerUser(String username, String password, String fullName,String contact)
    {
        if(userMap.containsKey(username))
        {
            System.out.println("Username Already taken, Please choose another..");
            return false;
        }
        User user = new User(username,password,fullName,contact);
        userMap.put(username,user);
        System.out.println("Registration Successfull..");
        return true;
    }

    public boolean loginUser(String username, String password)
    {
        if(!userMap.containsKey(username))
        {
            System.out.println("No user found with this username");
            return false;
        }

        User user = userMap.get(username);
        if(!user.getPassword().equals(password))
        {
            System.out.println("Invalid credentials...");
            return false;
        }

        currUser = user;
        System.out.println("Welcome "+ currUser.getFullName() + "!");
        return true;
    }

    public void logOutUser()
    {
        if(currUser != null)
        {
            System.out.println("Logged Out "+currUser.getFullName());
        }
        currUser = null;
    }

    public User getCurrUser()
    {
        return currUser;
    }

    public boolean isLoggedIn()
    {
        return currUser != null;
    }
}
