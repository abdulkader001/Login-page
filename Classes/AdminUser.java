package Classes;

import java.lang.*;

public class AdminUser extends User
{
    public AdminUser(String userId, String username, String password, String email)
    {
        super(userId, username, password, email);
    }
    
    @Override
    public String getUserType()
    {
        return "Administrator";
    }
    
    @Override
    public String getPermissions()
    {
        return "Full System Access - Manage All Users";
    }
}