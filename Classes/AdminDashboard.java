package Classes;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener, MouseListener
{
    JPanel panel;
    JLabel titleLabel, welcomeLabel, adminLabel;
    JButton manageUsersBtn, settingsBtn, logoutBtn;
    Color myColor, btnColor;
    Font titleFont, labelFont;
    User currentUser;
    
    public AdminDashboard(User user)
    {
        super("Admin Dashboard");
        this.currentUser = user;
        this.setSize(700, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        
        myColor = Color.WHITE;
        btnColor = new Color(108, 163, 172);
        titleFont = new Font("Cambria", Font.BOLD, 32);
        labelFont = new Font("Cambria", Font.PLAIN, 20);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(myColor);
        
        titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setBounds(210, 30, 350, 50);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.BLACK);
        panel.add(titleLabel);
        
        welcomeLabel = new JLabel("Welcome, Administrator!");
        welcomeLabel.setBounds(220, 100, 400, 40);
        welcomeLabel.setFont(labelFont);
        welcomeLabel.setForeground(Color.BLACK);
        panel.add(welcomeLabel);
        
        adminLabel = new JLabel("Permissions: " + currentUser.getPermissions());
        adminLabel.setBounds(130, 160, 450, 35);
        adminLabel.setFont(labelFont);
        adminLabel.setBackground(btnColor);
        adminLabel.setOpaque(true);
        adminLabel.setForeground(Color.WHITE);
        panel.add(adminLabel);
        
        manageUsersBtn = new JButton("Manage Users");
        manageUsersBtn.setBounds(220, 250, 260, 45);
        manageUsersBtn.setFont(labelFont);
        manageUsersBtn.setBackground(Color.GREEN);
        manageUsersBtn.setForeground(Color.WHITE);
        manageUsersBtn.addActionListener(this);
        manageUsersBtn.addMouseListener(this);
        panel.add(manageUsersBtn);
        
        settingsBtn = new JButton("Settings");
        settingsBtn.setBounds(180, 320, 150, 45);
        settingsBtn.setFont(labelFont);
        settingsBtn.setBackground(btnColor);
        settingsBtn.setForeground(Color.WHITE);
        settingsBtn.addActionListener(this);
        settingsBtn.addMouseListener(this);
        panel.add(settingsBtn);
        
        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(370, 320, 150, 45);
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
        if(me.getSource() == manageUsersBtn)
        {
            manageUsersBtn.setBackground(Color.ORANGE);
        }
        else if(me.getSource() == settingsBtn)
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
        if(me.getSource() == manageUsersBtn)
        {
            manageUsersBtn.setBackground(Color.GREEN);
        }
        else if(me.getSource() == settingsBtn)
        {
            settingsBtn.setBackground(btnColor);
        }
        else if(me.getSource() == logoutBtn)
        {
            logoutBtn.setBackground(Color.RED);
        }
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();
        
        if(manageUsersBtn.getText().equals(command))
        {
            JOptionPane.showMessageDialog(this, "User Management feature available!\nView and manage all system users.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
        else if(settingsBtn.getText().equals(command))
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