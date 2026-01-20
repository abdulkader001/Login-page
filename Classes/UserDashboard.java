package Classes;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UserDashboard extends JFrame implements ActionListener, MouseListener
{
    JPanel panel;
    JLabel titleLabel, welcomeLabel, usernameLabel, typeLabel;
    JButton settingsBtn, logoutBtn;
    Color myColor, btnColor;
    Font titleFont, labelFont;
    User currentUser;
    
    public UserDashboard(User user)
    {
        super("User Dashboard");
        this.currentUser = user;
        this.setSize(700, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        
        myColor = Color.WHITE;
        btnColor = new Color(108, 163, 172);
        titleFont = new Font("Cambria", Font.BOLD, 32);
        labelFont = new Font("Cambria", Font.PLAIN, 20);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(myColor);
        
        titleLabel = new JLabel("User Dashboard");
        titleLabel.setBounds(220, 30, 300, 50);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.BLACK);
        panel.add(titleLabel);
        
        welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + "!");
        welcomeLabel.setBounds(230, 100, 400, 40);
        welcomeLabel.setFont(labelFont);
        welcomeLabel.setForeground(Color.BLACK);
        panel.add(welcomeLabel);
        
        usernameLabel = new JLabel("Username: " + currentUser.getUsername());
        usernameLabel.setBounds(150, 170, 400, 35);
        usernameLabel.setFont(labelFont);
        usernameLabel.setBackground(btnColor);
        usernameLabel.setOpaque(true);
        usernameLabel.setForeground(Color.WHITE);
        panel.add(usernameLabel);
        
        typeLabel = new JLabel("Account Type: " + currentUser.getUserType());
        typeLabel.setBounds(150, 220, 400, 35);
        typeLabel.setFont(labelFont);
        typeLabel.setBackground(btnColor);
        typeLabel.setOpaque(true);
        typeLabel.setForeground(Color.WHITE);
        panel.add(typeLabel);
        
        settingsBtn = new JButton("Settings");
        settingsBtn.setBounds(180, 300, 150, 45);
        settingsBtn.setFont(labelFont);
        settingsBtn.setBackground(Color.GREEN);
        settingsBtn.setForeground(Color.WHITE);
        settingsBtn.addActionListener(this);
        settingsBtn.addMouseListener(this);
        panel.add(settingsBtn);
        
        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(370, 300, 150, 45);
        logoutBtn.setFont(labelFont);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.addActionListener(this);
        logoutBtn.addMouseListener(this);
        panel.add(logoutBtn);
        
        this.add(panel);
    }
    
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}
    
    public void mouseEntered(MouseEvent me)
    {
        if(me.getSource() == settingsBtn)
        {
            settingsBtn.setBackground(Color.ORANGE);
        }
        else if(me.getSource() == logoutBtn)
        {
            logoutBtn.setBackground(Color.ORANGE);
        }
    }
    
    public void mouseExited(MouseEvent me)
    {
        if(me.getSource() == settingsBtn)
        {
            settingsBtn.setBackground(Color.GREEN);
        }
        else if(me.getSource() == logoutBtn)
        {
            logoutBtn.setBackground(Color.RED);
        }
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();
        
        if(settingsBtn.getText().equals(command))
        {
            SettingsFrame sf = new SettingsFrame(currentUser);
            sf.setVisible(true);
            this.setVisible(false);
        }
        else if(logoutBtn.getText().equals(command))
        {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION)
            {
                LoginFrame lf = new LoginFrame();
                lf.setVisible(true);
                this.setVisible(false);
            }
        }
    }
}