package Classes;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SettingsFrame extends JFrame implements ActionListener, MouseListener
{
    JPanel panel;
    JLabel titleLabel, userLabel, emailLabel, passLabel, newPassLabel;
    JTextField userTF, emailTF;
    JPasswordField currentPassPF, newPassPF;
    JButton updateBtn, deleteBtn, backBtn;
    Color myColor, btnColor;
    Font titleFont, labelFont;
    User currentUser;
    UserRepository userRepo;
    
    public SettingsFrame(User user)
    {
        super("Settings - Update Profile");
        this.currentUser = user;
        this.setSize(700, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        
        myColor = Color.WHITE;
        btnColor = new Color(108, 163, 172);
        titleFont = new Font("Cambria", Font.BOLD, 30);
        labelFont = new Font("Cambria", Font.PLAIN, 18);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(myColor);
        
        titleLabel = new JLabel("Account Settings");
        titleLabel.setBounds(230, 30, 300, 40);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.BLACK);
        panel.add(titleLabel);
        
        userLabel = new JLabel("New Username:");
        userLabel.setBounds(120, 100, 180, 35);
        userLabel.setFont(labelFont);
        userLabel.setBackground(btnColor);
        userLabel.setOpaque(true);
        userLabel.setForeground(Color.WHITE);
        panel.add(userLabel);
        
        userTF = new JTextField(currentUser.getUsername());
        userTF.setBounds(310, 100, 300, 35);
        userTF.setFont(labelFont);
        userTF.setBackground(Color.LIGHT_GRAY);
        panel.add(userTF);
        
        emailLabel = new JLabel("New Email:");
        emailLabel.setBounds(120, 155, 180, 35);
        emailLabel.setFont(labelFont);
        emailLabel.setBackground(btnColor);
        emailLabel.setOpaque(true);
        emailLabel.setForeground(Color.WHITE);
        panel.add(emailLabel);
        
        emailTF = new JTextField(currentUser.getEmail());
        emailTF.setBounds(310, 155, 300, 35);
        emailTF.setFont(labelFont);
        emailTF.setBackground(Color.LIGHT_GRAY);
        panel.add(emailTF);
        
        passLabel = new JLabel("Current Password:");
        passLabel.setBounds(120, 210, 180, 35);
        passLabel.setFont(labelFont);
        passLabel.setBackground(btnColor);
        passLabel.setOpaque(true);
        passLabel.setForeground(Color.WHITE);
        panel.add(passLabel);
        
        currentPassPF = new JPasswordField();
        currentPassPF.setBounds(310, 210, 300, 35);
        currentPassPF.setFont(labelFont);
        currentPassPF.setEchoChar('*');
        currentPassPF.setBackground(Color.LIGHT_GRAY);
        panel.add(currentPassPF);
        
        newPassLabel = new JLabel("New Password:");
        newPassLabel.setBounds(120, 265, 180, 35);
        newPassLabel.setFont(labelFont);
        newPassLabel.setBackground(btnColor);
        newPassLabel.setOpaque(true);
        newPassLabel.setForeground(Color.WHITE);
        panel.add(newPassLabel);
        
        newPassPF = new JPasswordField();
        newPassPF.setBounds(310, 265, 300, 35);
        newPassPF.setFont(labelFont);
        newPassPF.setEchoChar('*');
        newPassPF.setBackground(Color.LIGHT_GRAY);
        panel.add(newPassPF);
        
        updateBtn = new JButton("Update Profile");
        updateBtn.setBounds(150, 360, 180, 45);
        updateBtn.setFont(labelFont);
        updateBtn.setBackground(Color.GREEN);
        updateBtn.setForeground(Color.WHITE);
        updateBtn.addActionListener(this);
        updateBtn.addMouseListener(this);
        panel.add(updateBtn);
        
        deleteBtn = new JButton("Delete Account");
        deleteBtn.setBounds(360, 360, 180, 45);
        deleteBtn.setFont(labelFont);
        deleteBtn.setBackground(Color.RED);
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(this);
        deleteBtn.addMouseListener(this);
        panel.add(deleteBtn);
        
        backBtn = new JButton("Back");
        backBtn.setBounds(270, 430, 150, 40);
        backBtn.setFont(labelFont);
        backBtn.setBackground(btnColor);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        backBtn.addMouseListener(this);
        panel.add(backBtn);
        
        this.add(panel);
        
        userRepo = new UserRepository();
    }
    
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}
    
    public void mouseEntered(MouseEvent me)
    {
        if(me.getSource() == updateBtn)
        {
            updateBtn.setBackground(Color.ORANGE);
        }
        else if(me.getSource() == deleteBtn)
        {
            deleteBtn.setBackground(Color.ORANGE);
        }
        else if(me.getSource() == backBtn)
        {
            backBtn.setBackground(Color.ORANGE);
        }
    }
    
    public void mouseExited(MouseEvent me)
    {
        if(me.getSource() == updateBtn)
        {
            updateBtn.setBackground(Color.GREEN);
        }
        else if(me.getSource() == deleteBtn)
        {
            deleteBtn.setBackground(Color.RED);
        }
        else if(me.getSource() == backBtn)
        {
            backBtn.setBackground(btnColor);
        }
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();
        
        if(updateBtn.getText().equals(command))
        {
            String newUsername = userTF.getText();
            String newEmail = emailTF.getText();
            String currentPass = new String(currentPassPF.getPassword());
            String newPass = new String(newPassPF.getPassword());
            
            try
            {
                if(newUsername.isEmpty() || newEmail.isEmpty() || currentPass.isEmpty())
                {
                    throw new Exception("Please fill required fields!");
                }
                
                if(!newEmail.contains("@") || !newEmail.contains("."))
                {
                    throw new Exception("Please enter a valid email address!");
                }
                
                if(!currentPass.equals(currentUser.getPassword()))
                {
                    throw new Exception("Current password is incorrect!");
                }
                
                String oldUsername = currentUser.getUsername();
                currentUser.setUsername(newUsername);
                currentUser.setEmail(newEmail);
                
                if(!newPass.isEmpty())
                {
                    currentUser.setPassword(newPass);
                }
                
                boolean success = userRepo.updateUser(oldUsername, currentUser);
                
                if(success)
                {
                    JOptionPane.showMessageDialog(this, "Profile updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                    if(currentUser instanceof AdminUser)
                    {
                        AdminDashboard ad = new AdminDashboard(currentUser);
                        ad.setVisible(true);
                    }
                    else
                    {
                        UserDashboard ud = new UserDashboard(currentUser);
                        ud.setVisible(true);
                    }
                    this.setVisible(false);
                }
                else
                {
                    throw new Exception("Username already exists!");
                }
            }
            catch(Exception e)
            {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if(deleteBtn.getText().equals(command))
        {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to permanently delete your account?\nThis action cannot be undone!", 
                "Delete Account", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if(confirm == JOptionPane.YES_OPTION)
            {
                try
                {
                    String password = JOptionPane.showInputDialog(this, "Enter your password to confirm deletion:");
                    
                    if(password == null || password.isEmpty())
                    {
                        throw new Exception("Password required for deletion!");
                    }
                    
                    if(!password.equals(currentUser.getPassword()))
                    {
                        throw new Exception("Incorrect password!");
                    }
                    
                    boolean success = userRepo.deleteUser(currentUser.getUsername());
                    
                    if(success)
                    {
                        JOptionPane.showMessageDialog(this, "Account deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        
                        LoginFrame lf = new LoginFrame();
                        lf.setVisible(true);
                        this.setVisible(false);
                    }
                    else
                    {
                        throw new Exception("Failed to delete account!");
                    }
                }
                catch(Exception e)
                {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        else if(backBtn.getText().equals(command))
        {
            if(currentUser instanceof AdminUser)
            {
                AdminDashboard ad = new AdminDashboard(currentUser);
                ad.setVisible(true);
            }
            else
            {
                UserDashboard ud = new UserDashboard(currentUser);
                ud.setVisible(true);
            }
            this.setVisible(false);
        }
    }
}