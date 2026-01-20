package Classes;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class RegistrationFrame extends JFrame implements ActionListener, MouseListener
{
    JPanel panel;
    JLabel titleLabel, userLabel, passLabel, repassLabel, emailLabel;
    JTextField userTF, emailTF;
    JPasswordField passPF, repassPF;
    JButton registerBtn, backBtn;
    Color myColor, btnColor;
    Font titleFont, labelFont;
    UserRepository userRepo;
    
    public RegistrationFrame()
    {
        super("User Management System - Registration");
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
        
        titleLabel = new JLabel("Create New Account");
        titleLabel.setBounds(220, 20, 350, 40);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.BLACK);
        panel.add(titleLabel);
        
        userLabel = new JLabel("Username:");
        userLabel.setBounds(100, 90, 150, 35);
        userLabel.setFont(labelFont);
        userLabel.setBackground(btnColor);
        userLabel.setOpaque(true);
        userLabel.setForeground(Color.WHITE);
        panel.add(userLabel);
        
        userTF = new JTextField();
        userTF.setBounds(260, 90, 350, 35);
        userTF.setFont(labelFont);
        userTF.setBackground(Color.LIGHT_GRAY);
        panel.add(userTF);
        
        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(100, 140, 150, 35);
        emailLabel.setFont(labelFont);
        emailLabel.setBackground(btnColor);
        emailLabel.setOpaque(true);
        emailLabel.setForeground(Color.WHITE);
        panel.add(emailLabel);
        
        emailTF = new JTextField();
        emailTF.setBounds(260, 140, 350, 35);
        emailTF.setFont(labelFont);
        emailTF.setBackground(Color.LIGHT_GRAY);
        panel.add(emailTF);
        
        passLabel = new JLabel("Password:");
        passLabel.setBounds(100, 190, 150, 35);
        passLabel.setFont(labelFont);
        passLabel.setBackground(btnColor);
        passLabel.setOpaque(true);
        passLabel.setForeground(Color.WHITE);
        panel.add(passLabel);
        
        passPF = new JPasswordField();
        passPF.setBounds(260, 190, 350, 35);
        passPF.setFont(labelFont);
        passPF.setEchoChar('*');
        passPF.setBackground(Color.LIGHT_GRAY);
        panel.add(passPF);
        
        repassLabel = new JLabel("Re-Password:");
        repassLabel.setBounds(100, 240, 150, 35);
        repassLabel.setFont(labelFont);
        repassLabel.setBackground(btnColor);
        repassLabel.setOpaque(true);
        repassLabel.setForeground(Color.WHITE);
        panel.add(repassLabel);
        
        repassPF = new JPasswordField();
        repassPF.setBounds(260, 240, 350, 35);
        repassPF.setFont(labelFont);
        repassPF.setEchoChar('*');
        repassPF.setBackground(Color.LIGHT_GRAY);
        panel.add(repassPF);
        
        registerBtn = new JButton("Register");
        registerBtn.setBounds(200, 330, 140, 45);
        registerBtn.setFont(labelFont);
        registerBtn.setBackground(Color.GREEN);
        registerBtn.setForeground(Color.WHITE);
        registerBtn.addActionListener(this);
        registerBtn.addMouseListener(this);
        panel.add(registerBtn);
        
        backBtn = new JButton("Back to Login");
        backBtn.setBounds(360, 330, 170, 45);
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
        if(me.getSource() == registerBtn)
        {
            registerBtn.setBackground(Color.ORANGE);
            registerBtn.setForeground(Color.BLACK);
        }
        else if(me.getSource() == backBtn)
        {
            backBtn.setBackground(Color.ORANGE);
            backBtn.setForeground(Color.BLACK);
        }
    }
    
    public void mouseExited(MouseEvent me)
    {
        if(me.getSource() == registerBtn)
        {
            registerBtn.setBackground(Color.GREEN);
            registerBtn.setForeground(Color.WHITE);
        }
        else if(me.getSource() == backBtn)
        {
            backBtn.setBackground(btnColor);
            backBtn.setForeground(Color.WHITE);
        }
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();
        
        if(registerBtn.getText().equals(command))
        {
            String username = userTF.getText().toLowerCase();
            String email = emailTF.getText();
            String password = new String(passPF.getPassword());
            String repassword = new String(repassPF.getPassword());
            
            try
            {
                if(username.isEmpty() || email.isEmpty() || password.isEmpty() || repassword.isEmpty())
                {
                    throw new Exception("Please fill all fields!");
                }
                
                if(!email.contains("@") || !email.contains("."))
                {
                    throw new Exception("Please enter a valid email address!");
                }
                
                if(!password.equals(repassword))
                {
                    throw new Exception("Passwords do not match!");
                }
                
                User newUser = new RegularUser("USR" + System.currentTimeMillis(), username, password, email);                
                boolean success = userRepo.insertUser(newUser);
                
                if(success)
                {
                    JOptionPane.showMessageDialog(this, "Registration Successful!\nUser Type: " + newUser.getUserType(), "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                    LoginFrame lf = new LoginFrame();
                    lf.setVisible(true);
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
        else if(backBtn.getText().equals(command))
        {
            LoginFrame lf = new LoginFrame();
            lf.setVisible(true);
            this.setVisible(false);
        }
    }
}