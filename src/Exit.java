import java.awt.*;
import javax.swing.*;

public class Exit implements IOOperations {

    FileHandling database;

    @SuppressWarnings("unused")
    @Override
    public void oper(FileHandling database, User user) {
        JFrame frame = Main.frame(700, 500);
        this.database = new FileHandling();
        frame.setLayout(null);  

        JLabel title = Main.label("Welcome to Library Management System");
        title.setFont(new Font("Tahoma", Font.BOLD, 21));
        title.setForeground(Color.BLACK);
        title.setBounds(50, 70, 600, 40);  
        frame.getContentPane().add(title);

        JLabel label1 = Main.label("Phone Number:");
        label1.setBounds(100, 150, 170, 40);  
        frame.getContentPane().add(label1);

        JTextField phonenumber = Main.textfield();
        phonenumber.setBounds(350, 150, 250, 40);  
        frame.getContentPane().add(phonenumber);

        JLabel label2 = Main.label("Email:");
        label2.setBounds(100, 200, 170, 40); 
        frame.getContentPane().add(label2);

        JTextField email = Main.textfield();
        email.setBounds(350, 200, 250, 40);  
        frame.getContentPane().add(email);

        JLabel label3 = Main.label("Password:");
        label3.setBounds(100, 250, 170, 40); 
        frame.getContentPane().add(label3);

        JPasswordField password = new JPasswordField();
        password.setFont(new Font("Tahoma", Font.BOLD, 17));
        password.setForeground(Color.black);
        password.setHorizontalAlignment(SwingConstants.CENTER);
        password.setBounds(350, 250, 250, 40);
        frame.getContentPane().add(password);


        JButton login = Main.button("Login");
        login.setBounds(150, 350, 150, 40);  
        frame.getContentPane().add(login);

        JButton newUser = Main.button("New User");
        newUser.setBounds(400, 350, 150, 40);  
        frame.getContentPane().add(newUser);

        
        login.addActionListener(e -> {
            if (validateFields(phonenumber, email, password)) {
                login(phonenumber.getText().toString(), email.getText().toString(), new String(password.getPassword()), frame);
            }
        });

       
        newUser.addActionListener(e -> {
            newuser();
            frame.dispose();
        });

        frame.setVisible(true);
    }

    private boolean validateFields(JTextField phonenumber, JTextField email, JPasswordField password) {
        if (phonenumber.getText().toString().isEmpty()) {
            JOptionPane.showMessageDialog(new JFrame(), "Phone number cannot be empty!");
            return false;
        }
        if (email.getText().toString().isEmpty()) {
            JOptionPane.showMessageDialog(new JFrame(), "Email cannot be empty!");
            return false;
        }
        if (password.getPassword().length == 0) {
            JOptionPane.showMessageDialog(new JFrame(), "Password cannot be empty!");
            return false;
        }
        return true;
    }

    private void login(String phonenumber, String email, String password, JFrame frame) {
        int n = database.login(phonenumber, email, password);
        if (n != -1) {
            User user = database.getUser(n);
            user.menu(database, user);
            frame.dispose();
        } else {
            JOptionPane.showMessageDialog(new JFrame(), "Invalid login credentials!");
        }
    }

    @SuppressWarnings("unused")
    private void newuser() {
        JFrame frame = Main.frame(700, 500);
        frame.setLayout(null);  

        JLabel title = Main.label("Create new account");
        title.setFont(new Font("Tahoma", Font.BOLD, 21));
        title.setForeground(Color.black);
        title.setBounds(50, 50, 600, 40);  
        frame.getContentPane().add(title);

        JLabel label0 = Main.label("Name:");
        label0.setBounds(100, 100, 170, 40);
        frame.getContentPane().add(label0);

        JLabel label1 = Main.label("Phone Number:");
        label1.setBounds(100, 150, 150, 40);
        frame.getContentPane().add(label1);

        JLabel label2 = Main.label("Email:");
        label2.setBounds(100, 200, 150, 40);
        frame.getContentPane().add(label2);

        JLabel label3 = Main.label("Password:");
        label3.setBounds(100, 250, 150, 40);
        frame.getContentPane().add(label3);

        JTextField name = Main.textfield();
        name.setBounds(350, 100, 250, 40);
        frame.getContentPane().add(name);

        JTextField phonenumber = Main.textfield();
        phonenumber.setBounds(350, 150, 250, 40);
        frame.getContentPane().add(phonenumber);

        JTextField email = Main.textfield();
        email.setBounds(350, 200, 250, 40);
        frame.getContentPane().add(email);

        JPasswordField password = new JPasswordField();
        password.setBounds(350, 250, 250, 40);
        frame.getContentPane().add(password);

        JRadioButton admin = Main.radioButton("Admin");
        admin.setBounds(350, 300, 100, 40);
        frame.getContentPane().add(admin);

        JRadioButton normaluser = Main.radioButton("Normal User");
        normaluser.setBounds(450, 300, 150, 40);
        frame.getContentPane().add(normaluser);

        JButton createacc = Main.button("Create Account");
        createacc.setBounds(150, 370, 150, 40);
        frame.getContentPane().add(createacc);

        JButton cancel = Main.button("Cancel");
        cancel.setBounds(450, 370, 150, 40);
        frame.getContentPane().add(cancel);

        admin.addActionListener(e -> {
            if (normaluser.isSelected()) {
                normaluser.setSelected(false);
            }
        });

        normaluser.addActionListener(e -> {
            if (admin.isSelected()) {
                admin.setSelected(false);
            }
        });

        createacc.addActionListener(e -> {
            if (database.userExists(name.getText().toString())) {
                JOptionPane.showMessageDialog(new JFrame(), "Username exists! Try another one.");
                return;
            }
            if (name.getText().toString().isEmpty()) {
                JOptionPane.showMessageDialog(new JFrame(), "Name cannot be empty!");
                return;
            }
            if (phonenumber.getText().toString().isEmpty()) {
                JOptionPane.showMessageDialog(new JFrame(), "Phone number cannot be empty!");
                return;
            }
            if (email.getText().toString().isEmpty()) {
                JOptionPane.showMessageDialog(new JFrame(), "Email cannot be empty!");
                return;
            }
            if (password.getPassword().length == 0) {
                JOptionPane.showMessageDialog(new JFrame(), "Password cannot be empty!");
                return;
            }
            if (!admin.isSelected() && !normaluser.isSelected()) {
                JOptionPane.showMessageDialog(new JFrame(), "You must choose account type!");
                return;
            }
            User user;
            String pass = new String(password.getPassword());
            if (admin.isSelected()) {
                user = new Admin(name.getText().toString(),
                        email.getText().toString(), phonenumber.getText().toString(), pass);
            } else {
                user = new NormalUser(name.getText().toString(),
                        email.getText().toString(), phonenumber.getText().toString(), pass);
            }
            frame.dispose();
            database.AddUser(user);
            user.menu(database, user);
        });

        cancel.addActionListener(e -> frame.dispose());

        frame.setVisible(true);
    }
}
