package Classes;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame implements ActionListener, MouseListener
{
    JPanel panel;
    JLabel titleLabel, userLabel, passLabel;
    JTextField userTF;
    JPasswordField passPF;
    JButton loginBtn, signupBtn, exitBtn;
    Color myColor, btnColor;
    Font titleFont, labelFont;
    UserRepository userRepo;
    
    public LoginFrame()
    {
        super("User Management System - Login");
        this.setSize(800, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        
        myColor = Color.WHITE;
        btnColor = new Color(108, 163, 172);
        titleFont = new Font("Cambria", Font.BOLD, 32);
        labelFont = new Font("Cambria", Font.PLAIN, 20);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(myColor);
        
        titleLabel = new JLabel("User Management System");
        titleLabel.setBounds(180, 30, 450, 50);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.BLACK);
        panel.add(titleLabel);
        
        userLabel = new JLabel("Username:");
        userLabel.setBounds(150, 120, 150, 40);
        userLabel.setFont(labelFont);
        userLabel.setBackground(btnColor);
        userLabel.setOpaque(true);
        userLabel.setForeground(Color.WHITE);
        panel.add(userLabel);
        
        userTF = new JTextField();
        userTF.setBounds(300, 120, 250, 40);
        userTF.setFont(labelFont);
        userTF.setBackground(Color.LIGHT_GRAY);
        panel.add(userTF);
        
        passLabel = new JLabel("Password:");
        passLabel.setBounds(150, 180, 150, 40);
        passLabel.setFont(labelFont);
        passLabel.setBackground(btnColor);
        passLabel.setOpaque(true);
        passLabel.setForeground(Color.WHITE);
        panel.add(passLabel);
        
        passPF = new JPasswordField();
        passPF.setBounds(300, 180, 250, 40);
        passPF.setFont(labelFont);
        passPF.setEchoChar('*');
        passPF.setBackground(Color.LIGHT_GRAY);
        panel.add(passPF);
        
        loginBtn = new JButton("Login");
        loginBtn.setBounds(200, 280, 120, 45);
        loginBtn.setFont(labelFont);
        loginBtn.setBackground(btnColor);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.addActionListener(this);
        loginBtn.addMouseListener(this);
        panel.add(loginBtn);
        
        signupBtn = new JButton("Sign Up");
        signupBtn.setBounds(340, 280, 120, 45);
        signupBtn.setFont(labelFont);
        signupBtn.setBackground(btnColor);
        signupBtn.setForeground(Color.WHITE);
        signupBtn.addActionListener(this);
        signupBtn.addMouseListener(this);
        panel.add(signupBtn);
        
        exitBtn = new JButton("Exit");
        exitBtn.setBounds(480, 280, 120, 45);
        exitBtn.setFont(labelFont);
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.addActionListener(this);
        exitBtn.addMouseListener(this);
        panel.add(exitBtn);
        
        this.add(panel);
        
        userRepo = new UserRepository();
    }
    
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}
    
    public void mouseEntered(MouseEvent me)
    {
        if(me.getSource() == loginBtn)
        {
            loginBtn.setBackground(Color.GREEN);
            loginBtn.setForeground(Color.BLACK);
        }
        else if(me.getSource() == signupBtn)
        {
            signupBtn.setBackground(Color.GREEN);
            signupBtn.setForeground(Color.BLACK);
        }
        else if(me.getSource() == exitBtn)
        {
            exitBtn.setBackground(Color.ORANGE);
            exitBtn.setForeground(Color.BLACK);
        }
    }
    
    public void mouseExited(MouseEvent me)
    {
        if(me.getSource() == loginBtn)
        {
            loginBtn.setBackground(btnColor);
            loginBtn.setForeground(Color.WHITE);
        }
        else if(me.getSource() == signupBtn)
        {
            signupBtn.setBackground(btnColor);
            signupBtn.setForeground(Color.WHITE);
        }
        else if(me.getSource() == exitBtn)
        {
            exitBtn.setBackground(Color.RED);
            exitBtn.setForeground(Color.WHITE);
        }
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();
        
        if(loginBtn.getText().equals(command))
        {
            String username = userTF.getText();
            String password = new String(passPF.getPassword());
            
            try
            {
                if(username.isEmpty() || password.isEmpty())
                {
                    throw new Exception("Please fill all fields!");
                }
                
                User user = userRepo.authenticateUser(username, password);
                
                if(user != null)
                {
                    JOptionPane.showMessageDialog(this, "Login Successful!\nWelcome " + user.getUserType() + ": " + username, "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                    if(user instanceof AdminUser)
                    {
                        AdminDashboard ad = new AdminDashboard(user);
                        ad.setVisible(true);
                        this.setVisible(false);
                    }
                    else
                    {
                        UserDashboard ud = new UserDashboard(user);
                        ud.setVisible(true);
                        this.setVisible(false);
                    }
                }
                else
                {
                    throw new Exception("Invalid Username or Password!");
                }
            }
            catch(Exception e)
            {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if(signupBtn.getText().equals(command))
        {
            RegistrationFrame rf = new RegistrationFrame();
            rf.setVisible(true);
            this.setVisible(false);
        }
        else if(exitBtn.getText().equals(command))
        {
            System.exit(0);
        }
    }
}