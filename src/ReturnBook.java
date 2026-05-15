import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ReturnBook implements IOOperations {

    @Override
    public void oper(FileHandling database, User user) {

        JFrame frame = Main.frame(400, 210);
        frame.setLayout(null);  

        JLabel title = Main.label("Return book");
        title.setBounds(20, 20, 360, 30);  
        frame.getContentPane().add(title);

        JPanel panel = new JPanel();
        panel.setLayout(null);  
        panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        panel.setBackground(null);
        panel.setBounds(20, 60, 360, 120);  

        JLabel label = Main.label("Book Name:");
        label.setBounds(10, 20, 120, 30);  
        JTextField name = Main.textfield();
        name.setBounds(140, 20, 200, 30);  

        JButton returnbook = Main.button("Return Book");
        returnbook.setBounds(10, 70, 150, 40); 
        JButton cancel = Main.button("Cancel");
        cancel.setBounds(180, 70, 150, 40);  

        panel.add(label);
        panel.add(name);
        panel.add(returnbook);
        panel.add(cancel);
        frame.getContentPane().add(panel);

        
        returnbook.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (name.getText().toString().matches("")) {
                    JOptionPane.showMessageDialog(new JFrame(), "Book name cannot be empty!");
                    return;
                }

                boolean bookReturned = false; 

                if (!database.getBrws().isEmpty()) {
                    for (Borrowing b : database.getBrws()) {
                        if (b.getBook().getName().matches(name.getText().toString()) && 
                                b.getUser().getName().matches(user.getName())) {
                            Book book = b.getBook();
                            int i = database.getAllBooks().indexOf(book);
                            if (b.getDaysLeft() > 0) {
                                JOptionPane.showMessageDialog(new JFrame(), "You are late!\n"
                                        + "You have to pay " + Math.abs(b.getDaysLeft() * 50) + " as fine");
                            }
                            book.setBrwcopies(book.getBrwcopies() + 1);
                            database.returnBook(b, book, i);
                            JOptionPane.showMessageDialog(new JFrame(), "Book returned\nThank you!");
                            frame.dispose();
                            bookReturned = true; 
                            break;
                        }
                    }
                    
                    if (!bookReturned) {
                        JOptionPane.showMessageDialog(new JFrame(), "You didn't borrow this book!");
                    }
                } else {
                    JOptionPane.showMessageDialog(new JFrame(), "You didn't borrow this book!");
                }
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
}
