import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class BorrowBook implements IOOperations {

    @SuppressWarnings("unused")
    @Override
    public void oper(FileHandling database, User user) {

        JFrame frame = Main.frame(400, 210);
        frame.setLayout(null); 

        JLabel title = Main.label("Borrow book");
        title.setBounds(100, 10, 200, 30);  
        frame.getContentPane().add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(null);  
        panel.setBounds(20, 50, 360, 120);  
        panel.setBackground(null);

        JLabel label = Main.label("Book Name:");
        label.setBounds(20, 20, 120, 30);  
        JTextField name = Main.textfield();
        name.setBounds(150, 20, 200, 30);  

        JButton borrow = Main.button("Borrow Book");
        borrow.setBounds(20, 70, 150, 30);  
        JButton cancel = Main.button("Cancel");
        cancel.setBounds(190, 70, 150, 30);  

        panel.add(label);
        panel.add(name);
        panel.add(borrow);
        panel.add(cancel);

        borrow.addActionListener(e -> {
            if (name.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Book name cannot be empty!");
                return;
            }

            int i = database.getBook(name.getText().trim());
            if (i > -1) {
                Book book = database.getBook(i);
                boolean alreadyBorrowed = database.getBrws().stream()
                        .anyMatch(b -> b.getBook().getName().equals(name.getText().trim()) && b.getUser().getName().equals(user.getName()));

                if (alreadyBorrowed) {
                    JOptionPane.showMessageDialog(frame, "You have already borrowed this book!");
                    return;
                }

                if (book.getBrwcopies() > 0) {
                    Borrowing borrowing = new Borrowing(book, user);
                    book.setBrwcopies(book.getBrwcopies() - 1);
                    database.borrowBook(borrowing, book, i);

                    JOptionPane.showMessageDialog(frame,
                            "You must return the book within 16 days.\nExpiry date: " + borrowing.getFinish() + "\nEnjoy!");

                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "This book isn't available for borrowing.");
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Book doesn't exist!");
            }
        });

        cancel.addActionListener(e -> frame.dispose());

        frame.getContentPane().add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
