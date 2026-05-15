import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public abstract class User {
    
    protected String name;
    protected String email;
    protected String phonenumber;
    protected String password;
    
    protected IOOperations[] operations;
    
    public User() {}
    
    public User(String name) {
        this.name = name;
    }
    
    public User(String name, String email, String phonenumber, String password) {
        this.name = name;
        this.email = email;
        this.phonenumber = phonenumber;
        this.password = password;
    }

    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPhoneNumber() {
        return phonenumber;
    }
    
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    abstract public String toString();
    
    abstract public void menu(FileHandling database, User user);
    
    public JFrame frame(String[] data, FileHandling database, User user, String dashboardTitle, Color bgColor, Color titleColor) {
        JFrame frame = new JFrame();
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setTitle("Library Management System");
        frame.setLayout(null);  
        frame.getContentPane().setBackground(bgColor);  
        frame.setBackground(bgColor);

        JLabel label0 = Main.label(dashboardTitle);
        label0.setBounds(100, 10, 500, 30); 
        label0.setFont(new Font("Tahoma", Font.BOLD, 21));  
        label0.setForeground(titleColor); 
        frame.getContentPane().add(label0);
        
        JLabel label1 = Main.label("Welcome " + this.name);
        label1.setBounds(100, 50, 500, 30);  
        label1.setForeground(titleColor);
        frame.getContentPane().add(label1);

        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));
        panel.setLayout(null); 
        panel.setBackground(null);
        panel.setBounds(20, 100, 660, 360); 

        for (int i = 0; i < data.length; i++) {
            JButton button = new JButton(data[i]);
            button.setFont(new Font("Tahoma", Font.BOLD, 17));
            button.setForeground(Color.white);
            button.setHorizontalAlignment(SwingConstants.CENTER);
            button.setBackground(Color.decode("#1da1f2"));
            button.setBorder(null);
            int index = i;
            button.setBounds(10, i * 50, 640, 40); 
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {        
                    operations[index].oper(database, user);
                    if (data[index].matches("Exit") || data[index].matches("Delete all data")) {
                        frame.dispose();
                    }
                }
            });
            panel.add(button);
        }
        frame.getContentPane().add(panel);
        return frame;
    }
}
