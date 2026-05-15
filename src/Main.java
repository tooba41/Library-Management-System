import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Main {
    static FileHandling database;

    public static void main(String[] args) {
        database = new FileHandling();

        // GUI for login screen
        JFrame frame = frame(700, 500);
        frame.setLayout(null);

        JLabel title = label("Welcome to Library Management System");
        title.setBounds(50, 70, 600, 40);
        frame.getContentPane().add(title);

        JLabel label1 = label("Phone Number:");
        label1.setBounds(100, 150, 170, 40);
        frame.getContentPane().add(label1);

        JLabel label2 = label("Email:");
        label2.setBounds(100, 200, 170, 40);
        frame.getContentPane().add(label2);

        JLabel label3 = label("Password:");
        label3.setBounds(100, 250, 170, 40);
        frame.getContentPane().add(label3);

        JTextField phonenumber = textfield();
        phonenumber.setBounds(350, 150, 250, 40);
        frame.getContentPane().add(phonenumber);

        JTextField email = textfield();
        email.setBounds(350, 200, 250, 40);
        frame.getContentPane().add(email);

        // Use JPasswordField instead of JTextField
        JPasswordField password = new JPasswordField();
        password.setFont(new Font("Tahoma", Font.BOLD, 17));
        password.setForeground(Color.black);
        password.setHorizontalAlignment(SwingConstants.CENTER);
        password.setBounds(350, 250, 250, 40);
        frame.getContentPane().add(password);

        JButton login = button("Login");
        login.setBounds(150, 350, 150, 40);
        frame.getContentPane().add(login);

        JButton newUser = button("New User");
        newUser.setBounds(400, 350, 150, 40);
        frame.getContentPane().add(newUser);

        login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (phonenumber.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(new JFrame(), "Phone number cannot be empty!");
                    return;
                }
                if (email.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(new JFrame(), "Email cannot be empty!");
                    return;
                }
                // Get password from JPasswordField
                String passwordText = new String(password.getPassword());
                login(phonenumber.getText(), email.getText(), frame, passwordText);
            }
        });

        newUser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newuser();
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }

    private static void login(String phonenumber, String email, JFrame frame, String password) {
        int n = database.login(phonenumber, email, password);
        if (n != -1) {
            User user = database.getUser(n);
            user.menu(database, user);
            frame.dispose();
        } else {
            JOptionPane.showMessageDialog(new JFrame(), "User doesn't exist");
        }
    }

    @SuppressWarnings("unused")
    private static void newuser() {
        JFrame frame = frame(700, 500);
        frame.setLayout(null);
        JLabel title = label("Create new account");
        title.setBounds(50, 50, 600, 40);
        frame.getContentPane().add(title);

        JLabel label0 = label("Name:");
        label0.setBounds(100, 100, 170, 40);
        frame.getContentPane().add(label0);

        JLabel label1 = label("Phone Number:");
        label1.setBounds(100, 150, 150, 40);
        frame.getContentPane().add(label1);

        JLabel label2 = label("Email:");
        label2.setBounds(100, 200, 150, 40);
        frame.getContentPane().add(label2);

        JLabel label3 = label("Password:");
        label3.setBounds(100, 250, 150, 40);
        frame.getContentPane().add(label3);

        JTextField name = textfield();
        name.setBounds(350, 100, 250, 40);
        frame.getContentPane().add(name);

        JTextField phonenumber = textfield();
        phonenumber.setBounds(350, 150, 250, 40);
        frame.getContentPane().add(phonenumber);

        JTextField email = textfield();
        email.setBounds(350, 200, 250, 40);
        frame.getContentPane().add(email);

        JPasswordField password = new JPasswordField();
        password.setFont(new Font("Tahoma", Font.BOLD, 17));
        password.setForeground(Color.black);
        password.setHorizontalAlignment(SwingConstants.CENTER);
        password.setBounds(350, 250, 250, 40);
        frame.getContentPane().add(password);


        JRadioButton admin = radioButton("Admin");
        admin.setBounds(350, 300, 100, 40);
        frame.getContentPane().add(admin);

        JRadioButton normaluser = radioButton("Normal User");
        normaluser.setBounds(450, 300, 150, 40);
        frame.getContentPane().add(normaluser);

        JButton createacc = button("Create Account");
        createacc.setBounds(150, 370, 150, 40);
        frame.getContentPane().add(createacc);

        JButton cancel = button("Cancel");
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

        createacc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (database.userExists(name.getText())) {
                    JOptionPane.showMessageDialog(new JFrame(), "Username exists!\nTry another one");
                    return;
                }
                if (name.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(new JFrame(), "Name cannot be empty!");
                    return;
                }
                if (phonenumber.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(new JFrame(), "Phone number cannot be empty!");
                    return;
                }
                if (email.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(new JFrame(), "Email cannot be empty!");
                    return;
                }
                // Get password from JPasswordField
                String passwordText = new String(password.getPassword());
                if (passwordText.isEmpty()) {
                    JOptionPane.showMessageDialog(new JFrame(), "Password cannot be empty!");
                    return;
                }

                User user;
                if (admin.isSelected()) {
                    user = new Admin(name.getText(), email.getText(), phonenumber.getText(), passwordText);
                } else if (normaluser.isSelected()) {
                    user = new NormalUser(name.getText(), email.getText(), phonenumber.getText(), passwordText);
                } else {
                    JOptionPane.showMessageDialog(new JFrame(), "Please select a user type (Admin or Normal User)!");
                    return;
                }

                JOptionPane.showMessageDialog(new JFrame(), "User created successfully!");
                frame.dispose();
                database.AddUser(user);
                user.menu(database, user);
            }
        });

        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }

    
    public static JFrame frame(int width, int height) {
        JFrame frame = new JFrame();
        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setTitle("Library Management System");
        frame.setLayout(null);
        frame.setBackground(Color.white);
        frame.getContentPane().setBackground(Color.white);
        return frame;
    }

    public static JLabel label(String text) {
        JLabel label1 = new JLabel(text);
        label1.setHorizontalAlignment(SwingConstants.CENTER);
        label1.setFont(new Font("Tahoma", Font.BOLD, 17));
        label1.setForeground(Color.black);
        return label1;
    }

    public static JTextField textfield() {
        JTextField textfield1 = new JTextField();
        textfield1.setFont(new Font("Tahoma", Font.BOLD, 17));
        textfield1.setForeground(Color.black);
        textfield1.setHorizontalAlignment(SwingConstants.CENTER);
        return textfield1;
    }

    public static JButton button(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Tahoma", Font.BOLD, 17));
        button.setForeground(Color.white);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setBackground(Color.decode("#1da1f2"));
        button.setBorder(null);
        return button;
    }

    public static JRadioButton radioButton(String text) {
        JRadioButton radioButton = new JRadioButton(text);
        radioButton.setFont(new Font("Tahoma", Font.BOLD, 14));
        return radioButton;
    }
}
