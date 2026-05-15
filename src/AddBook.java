import java.awt.BorderLayout;
import javax.swing.*;

public class AddBook implements IOOperations {

    @SuppressWarnings("unused")
    @Override
    public void oper(FileHandling database, User user) {

        JFrame frame = Main.frame(500, 600);
        frame.setLayout(null); 

        JLabel title = Main.label("Add new book");
        title.setBounds(150, 10, 200, 30); 
        frame.getContentPane().add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(null); 
        panel.setBounds(20, 50, 460, 500); 
        panel.setBackground(null);

        JLabel label1 = Main.label("Book Name:");
        label1.setBounds(30, 60, 150, 25);
        JTextField name = Main.textfield();
        name.setBounds(200, 60, 200, 30);

        JLabel label2 = Main.label("Book Author:");
        label2.setBounds(30, 100, 150, 25);
        JTextField author = Main.textfield();
        author.setBounds(200, 100, 200, 30);

        JLabel label3 = Main.label("Book Publisher:");
        label3.setBounds(30, 140, 150, 25);
        JTextField pub = Main.textfield();
        pub.setBounds(200, 140, 200, 30);

        JLabel label4 = Main.label("Book Collection:");
        label4.setBounds(30, 180, 170, 25);
        JTextField bca = Main.textfield();
        bca.setBounds(200, 180, 200, 30);

        JLabel label5 = Main.label("Qty:");
        label5.setBounds(30, 220, 150, 25);
        JTextField qty = Main.textfield();
        qty.setBounds(200, 220, 200, 30);

        JLabel label6 = Main.label("Price:");
        label6.setBounds(30, 260, 170, 25);
        JTextField price = Main.textfield();
        price.setBounds(200, 260, 200, 30);

        JLabel label7 = Main.label("Borrowing Copies:");
        label7.setBounds(30, 300, 160, 25);
        JTextField brwcpis = Main.textfield();
        brwcpis.setBounds(200, 300, 200, 30);

        JButton addbook = Main.button("Add Book");
        addbook.setBounds(100, 400, 120, 40);

        JButton cancel = Main.button("Cancel");
        cancel.setBounds(250, 400, 120, 40);

        panel.add(label1);
        panel.add(name);
        panel.add(label2);
        panel.add(author);
        panel.add(label3);
        panel.add(pub);
        panel.add(label4);
        panel.add(bca);
        panel.add(label5);
        panel.add(qty);
        panel.add(label6);
        panel.add(price);
        panel.add(label7);
        panel.add(brwcpis);
        panel.add(addbook);
        panel.add(cancel);

        frame.getContentPane().add(panel, BorderLayout.CENTER);

        addbook.addActionListener(e -> {
            try {
                if (name.getText().trim().isEmpty() || author.getText().trim().isEmpty() ||
                        pub.getText().trim().isEmpty() || bca.getText().trim().isEmpty() ||
                        qty.getText().trim().isEmpty() || price.getText().trim().isEmpty() ||
                        brwcpis.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "All fields are required!");
                    return;
                }

                int quantity = Integer.parseInt(qty.getText().trim());
                double bookPrice = Double.parseDouble(price.getText().trim());
                int borrowingCopies = Integer.parseInt(brwcpis.getText().trim());

                if (database.getBook(name.getText().trim()) > -1) {
                    JOptionPane.showMessageDialog(frame, "A book with this name already exists!");
                    return;
                }

                Book book = new Book();
                book.setName(name.getText().trim());
                book.setAuthor(author.getText().trim());
                book.setPublisher(pub.getText().trim());
                book.setAdress(bca.getText().trim());
                book.setQty(quantity);
                book.setPrice(bookPrice);
                book.setBrwcopies(borrowingCopies);

                database.addBook(book);
                JOptionPane.showMessageDialog(frame, "Book added successfully!");
                frame.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Quantity and Price must be numeric values!");
            }
        });

        cancel.addActionListener(e -> frame.dispose());

        frame.setVisible(true);
    }
}
