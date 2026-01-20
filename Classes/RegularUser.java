package Classes;

import java.lang.*;

public class RegularUser extends User
{
    public RegularUser(String userId, String username, String password, String email)
    {
        super(userId, username, password, email);
    }
    
    @Override
    public String getUserType()
    {
        return "Regular User";
    }
    
    @Override
    public String getPermissions()
    {
        return "View and Edit Own Profile";
    }
}