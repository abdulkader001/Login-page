package Classes;

import java.lang.*;
import java.io.*;
import java.util.*;

public class UserRepository
{
    private static final String USER_FILE = "Data/user_data.txt";
    private static final String ADMIN_FILE = "Data/admin_data.txt";
    
    public UserRepository()
    {
        File dataFolder = new File("Data");
        if (!dataFolder.exists())
        {
            dataFolder.mkdir();
        }
        
        File adminFile = new File(ADMIN_FILE);
        if (!adminFile.exists())
        {
            createDefaultAdmin();
        }
    }
    
    private void createDefaultAdmin()
    {
        try
        {
            FileWriter fw = new FileWriter(ADMIN_FILE, true);
            fw.write("User Name: admin\n");
            fw.write("Password: admin123\n");
            fw.write("Email: admin@system.com\n");
            fw.write("-------------------------\n");
            fw.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
    
    public boolean insertUser(User user)
    {
        if (usernameExists(user.getUsername()))
        {
            return false;
        }
        
        try
        {
            FileWriter fw = new FileWriter(USER_FILE, true);
            fw.write("User Name : " + user.getUsername() + "\n");
            fw.write("Password : " + user.getPassword() + "\n");
            fw.write("Email : " + user.getEmail() + "\n");
            fw.write("-------------------------\n");
            fw.close();
            return true;
        }
        catch(IOException e)
        {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean usernameExists(String username)
    {
        try
        {
            File file = new File(USER_FILE);
            if (file.exists())
            {
                BufferedReader br = new BufferedReader(new FileReader(USER_FILE));
                String line;
                while ((line = br.readLine()) != null)
                {
                    if (line.startsWith("User Name : ") && !line.startsWith("#Removed!"))
                    {
                        String existingUsername = line.substring(12).trim();
                        if (existingUsername.equals(username))
                        {
                            br.close();
                            return true;
                        }
                    }
                }
                br.close();
            }
            
            File adminFile = new File(ADMIN_FILE);
            if (adminFile.exists())
            {
                BufferedReader br = new BufferedReader(new FileReader(ADMIN_FILE));
                String line;
                while ((line = br.readLine()) != null)
                {
                    if (line.startsWith("User Name: "))
                    {
                        String existingUsername = line.substring(11).trim();
                        if (existingUsername.equals(username))
                        {
                            br.close();
                            return true;
                        }
                    }
                }
                br.close();
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        return false;
    }
    
    public User authenticateUser(String username, String password)
    {
        try
        {
            File adminFile = new File(ADMIN_FILE);
            if (adminFile.exists())
            {
                BufferedReader br = new BufferedReader(new FileReader(ADMIN_FILE));
                String line;
                String savedUsername = "";
                String savedPassword = "";
                String savedEmail = "";
                
                while ((line = br.readLine()) != null)
                {
                    if (line.startsWith("User Name: "))
                    {
                        savedUsername = line.substring(11).trim();
                    }
                    else if (line.startsWith("Password: "))
                    {
                        savedPassword = line.substring(10).trim();
                    }
                    else if (line.startsWith("Email: "))
                    {
                        savedEmail = line.substring(7).trim();
                        
                        if (savedUsername.equals(username) && savedPassword.equals(password))
                        {
                            br.close();
                            return new AdminUser("ADMIN" + System.currentTimeMillis(), username, password, savedEmail);
                        }
                    }
                }
                br.close();
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        
        try
        {
            File userFile = new File(USER_FILE);
            if (userFile.exists())
            {
                BufferedReader br = new BufferedReader(new FileReader(USER_FILE));
                String line;
                String savedUsername = "";
                String savedPassword = "";
                String savedEmail = "";
                boolean isRemoved = false;
                
                while ((line = br.readLine()) != null)
                {
                    if (line.startsWith("#Removed!"))
                    {
                        isRemoved = true;
                        continue;
                    }
                    
                    if (line.startsWith("-------------------------"))
                    {
                        isRemoved = false;
                        continue;
                    }
                    
                    if (line.startsWith("User Name : "))
                    {
                        savedUsername = line.substring(12).trim();
                    }
                    else if (line.startsWith("Password : "))
                    {
                        savedPassword = line.substring(11).trim();
                    }
                    else if (line.startsWith("Email : "))
                    {
                        savedEmail = line.substring(8).trim();
                        
                        if (!isRemoved && savedUsername.equals(username) && savedPassword.equals(password))
                        {
                            br.close();
                            return new RegularUser("USR" + System.currentTimeMillis(), username, password, savedEmail);
                        }
                    }
                }
                br.close();
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        
        return null;
    }
    
    public boolean updateUser(String oldUsername, User updatedUser)
    {
        try
        {
            File inputFile = new File(USER_FILE);
            File tempFile = new File("Data/temp_user_data.txt");
            
            if (!inputFile.exists())
            {
                return false;
            }
            
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            FileWriter fw = new FileWriter(tempFile);
            
            String line;
            boolean userFound = false;
            boolean isRemoved = false;
            
            while ((line = br.readLine()) != null)
            {
                if (line.startsWith("#Removed!"))
                {
                    isRemoved = true;
                    fw.write(line + "\n");
                    continue;
                }
                
                if (line.startsWith("-------------------------"))
                {
                    isRemoved = false;
                    fw.write(line + "\n");
                    continue;
                }
                
                if (!isRemoved && line.startsWith("User Name : "))
                {
                    String currentUsername = line.substring(12).trim();
                    if (currentUsername.equals(oldUsername))
                    {
                        userFound = true;
                        fw.write("User Name : " + updatedUser.getUsername() + "\n");
                        
                        line = br.readLine();
                        fw.write("Password : " + updatedUser.getPassword() + "\n");
                        
                        line = br.readLine();
                        fw.write("Email : " + updatedUser.getEmail() + "\n");
                        
                        while ((line = br.readLine()) != null && !line.startsWith("-------------------------"))
                        {
                            fw.write(line + "\n");
                        }
                        if (line != null)
                        {
                            fw.write(line + "\n");
                        }
                        continue;
                    }
                }
                
                fw.write(line + "\n");
            }
            
            br.close();
            fw.close();
            
            if (userFound)
            {
                inputFile.delete();
                tempFile.renameTo(inputFile);
                return true;
            }
            else
            {
                tempFile.delete();
                return false;
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteUser(String username)
    {
        try
        {
            File inputFile = new File(USER_FILE);
            File tempFile = new File("Data/temp_user_data.txt");
            
            if (!inputFile.exists())
            {
                return false;
            }
            
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            FileWriter fw = new FileWriter(tempFile);
            
            String line;
            boolean userFound = false;
            boolean currentUserBlock = false;
            
            while ((line = br.readLine()) != null)
            {
                if (line.startsWith("-------------------------"))
                {
                    currentUserBlock = false;
                    fw.write(line + "\n");
                    continue;
                }
                
                if (line.startsWith("User Name : "))
                {
                    String currentUsername = line.substring(12).trim();
                    if (currentUsername.equals(username))
                    {
                        userFound = true;
                        currentUserBlock = true;
                        fw.write("#Removed! " + line + "\n");
                        continue;
                    }
                }
                
                if (currentUserBlock && !line.startsWith("#Removed!"))
                {
                    fw.write("#Removed! " + line + "\n");
                }
                else
                {
                    fw.write(line + "\n");
                }
            }
            
            br.close();
            fw.close();
            
            if (userFound)
            {
                inputFile.delete();
                tempFile.renameTo(inputFile);
                return true;
            }
            else
            {
                tempFile.delete();
                return false;
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();
            return false;
        }
    }
}