import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalculateFine implements IOOperations {

    @SuppressWarnings("unused")
	@Override
    public void oper(FileHandling database, User user) {

        
        JFrame frame = Main.frame(400, 210);
        frame.setLayout(null);

        
        JLabel title = Main.label("Calculate Fine");
        title.setBounds(100, 10, 200, 30);  
        frame.getContentPane().add(title);

       
        JPanel panel = new JPanel();
        panel.setLayout(null);  
        panel.setBounds(20, 50, 360, 120);  
        panel.setBackground(null);

        
        JLabel label = Main.label("Book Name:");
        label.setBounds(20, 20, 120, 30);  
        JTextField name = Main.textfield();
        name.setBounds(140, 20, 200, 30);  

        
        JButton calc = Main.button("Calculate Fine");
        calc.setBounds(20, 70, 150, 30);  
        JButton cancel = Main.button("Cancel");
        cancel.setBounds(190, 70, 150, 30);  

        
        panel.add(label);
        panel.add(name);
        panel.add(calc);
        panel.add(cancel);

        calc.addActionListener(e -> {
            if (name.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(new JFrame(), "Book name cannot be empty!");
                return;
            }
            
            boolean found = false;
            for (Borrowing b : database.getBrws()) {
                if (b.getBook().getName().equals(name.getText().trim()) &&
                    b.getUser().getName().equals(user.getName())) {
                    if (b.getDaysLeft() > 0) {
                        JOptionPane.showMessageDialog(new JFrame(),
                                "You are late!\nYou have to pay " + b.getDaysLeft() * 50 + " as fine");
                    } else {
                        JOptionPane.showMessageDialog(new JFrame(),
                                "You don't have to pay fine");
                    }
                    found = true;
                    frame.dispose();  
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(new JFrame(), "You didn't borrow this book!");
            }
        });

     
        cancel.addActionListener(e -> frame.dispose());

       
        frame.getContentPane().add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
