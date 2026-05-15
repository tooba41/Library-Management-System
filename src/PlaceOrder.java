import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class PlaceOrder implements IOOperations {

    @Override
    public void oper(FileHandling database, User user) {
        
        JFrame frame = Main.frame(450, 270);
        frame.setLayout(null); 

        
        JLabel title = Main.label("Place Order");
        title.setBounds(140, 10, 200, 30); 
        frame.getContentPane().add(title);

        
        JPanel panel = new JPanel();
        panel.setLayout(null);
        
        panel.setBounds(20, 50, 400, 170);

        
        JLabel label = Main.label("Book Name:");
        label.setBounds(30, 20, 120, 30);
        JTextField name = Main.textfield();
        name.setBounds(160, 20, 200, 30);

        JLabel label2 = Main.label("Qty:");
        label2.setBounds(30, 70, 100, 30);
        JTextField qty = Main.textfield();
        qty.setBounds(160, 70, 200, 30);

        JButton placeorder = Main.button("Place Order");
        placeorder.setBounds(30, 120, 150, 30);
        JButton cancel = Main.button("Cancel");
        cancel.setBounds(200, 120, 150, 30);

        // Add action listeners
        placeorder.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Validate inputs
                if (name.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Book name cannot be empty!");
                    return;
                }
                if (qty.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Qty cannot be empty!");
                    return;
                }
                try {
                    Integer.parseInt(qty.getText());
                } catch (NumberFormatException e1) {
                    JOptionPane.showMessageDialog(frame, "Qty must be an integer!");
                    return;
                }

                // Process order
                int bookIndex = database.getBook(name.getText());
                if (bookIndex <= -1) {
                    JOptionPane.showMessageDialog(frame, "Book doesn't exist!");
                } else {
                    Book book = database.getBook(bookIndex);
                    int qt = Integer.parseInt(qty.getText());

                    // Confirmation dialog
                    JDialog confirmDialog = new JDialog(frame, "Confirm Order", true);
                    confirmDialog.setLayout(null);
                    confirmDialog.setSize(350, 200);
                    confirmDialog.setLocationRelativeTo(frame); 
                    confirmDialog.getContentPane().setBackground(new Color(245, 245, 245)); 

                    JLabel confirmLabel = new JLabel(
                            "<html>Are you sure you want to order:<br><b>\"" + book.getName() +
                            "\"</b><br>Quantity: <b>" + qt + "</b>?</html>", SwingConstants.CENTER);
                    confirmLabel.setBounds(30, 20, 280, 60);

                    JButton yesButton = Main.button("Yes");
                    yesButton.setBounds(50, 100, 100, 30);
                    JButton noButton = Main.button("No");
                    noButton.setBounds(180, 100, 100, 30);

                    yesButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            // Create and save order
                            Order order = new Order();
                            order.setBook(book);
                            order.setUser(user);
                            order.setQty(qt);
                            order.setPrice(book.getPrice() * qt);

                            // Update book quantity
                            book.setQty(book.getQty() - qt);
                            database.addOrder(order, book, bookIndex);

                            // Success message
                            JOptionPane.showMessageDialog(frame, "Order placed successfully!");
                            confirmDialog.dispose();
                            frame.dispose();

                            // Display order history
                            displayOrderHistory(database, user);
                        }
                    });

                    noButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            confirmDialog.dispose();
                        }
                    });

                    confirmDialog.add(confirmLabel);
                    confirmDialog.add(yesButton);
                    confirmDialog.add(noButton);
                    confirmDialog.setVisible(true);
                }
            }
        });

        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });

        // Add components to the panel
        panel.add(label);
        panel.add(name);
        panel.add(label2);
        panel.add(qty);
        panel.add(placeorder);
        panel.add(cancel);

        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    
    private void displayOrderHistory(FileHandling database, User user) {
        JFrame historyFrame = Main.frame(450, 300);
        historyFrame.setLayout(null);
        JLabel title = Main.label("Order History");
        title.setBounds(20, 10, 200, 30);
        historyFrame.getContentPane().add(title);

        StringBuilder history = new StringBuilder("<html>");
        for (Order order : database.getUserOrders(user)) {
            history.append("Book: ").append(order.getBook().getName())
                    .append(", Qty: ").append(order.getQty())
                    .append(", Price: ").append(order.getPrice())
                    .append("<br>");
        }
        history.append("</html>");

        JLabel historyLabel = new JLabel(history.toString());
        historyLabel.setBounds(30, 50, 200, 30);
        historyFrame.getContentPane().add(historyLabel);

        historyFrame.setVisible(true);
    }
}
