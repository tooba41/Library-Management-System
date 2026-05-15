import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import javax.swing.JTextField;

public class ViewOrders implements IOOperations {

    @Override
    public void oper(FileHandling database, User user) {

        JFrame frame = Main.frame(400, 210);
        frame.setLayout(null); 
        JLabel title = Main.label("View Orders");
        title.setBounds(150, 10, 200, 30);  
        frame.getContentPane().add(title);

        
        JLabel label = Main.label("Book Name:");
        JTextField name = Main.textfield();
        JButton view = Main.button("View Orders");
        JButton cancel = Main.button("Cancel");

       
        label.setBounds(50, 60, 120, 30);  
        name.setBounds(160, 60, 150, 30); 
        view.setBounds(50, 110, 150, 30);  
        cancel.setBounds(220, 110, 100, 30);  

       
        frame.getContentPane().add(label);
        frame.getContentPane().add(name);
        frame.getContentPane().add(view);
        frame.getContentPane().add(cancel);

        // View button action listener
        view.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (name.getText().toString().matches("")) {
                    JOptionPane.showMessageDialog(new JFrame(), "Book name cannot be empty!");
                    return;
                }
                int i = database.getBook(name.getText().toString());
                if (i > -1) {
                    viewOrders(name.getText().toString(), database);
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(new JFrame(), "Book doesn't exist!");
                }
            }
        });

        // Cancel button action listener
        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }

    private void viewOrders(String bookname, FileHandling database) {

        int rows = 1;
        for (Order order : database.getAllOrders()) {
            if (order.getBook().getName().matches(bookname)) {
                rows++;
            }
        }
        int height = rows * 55 + 100;
        JFrame frame = Main.frame(700, height);

        JLabel title = Main.label("View Orders");
        title.setBounds(150, 10, 200, 30);  
        frame.getContentPane().add(title);

        
        int yOffset = 60;  

       
        String[] row1 = new String[]{"Book", "User", "Qty", "Price"};
        for (int i = 0; i < row1.length; i++) {
            JLabel headerLabel = label(row1[i]);
            headerLabel.setBounds(50 + (i * 120), yOffset, 120, 30);
            frame.getContentPane().add(headerLabel);
        }

       
        for (Order order : database.getAllOrders()) {
            if (order.getBook().getName().matches(bookname)) {
                yOffset += 40;  

                JLabel label1 = label(order.getBook().getName());
                label1.setBounds(50, yOffset, 120, 30);
                frame.getContentPane().add(label1);

                JLabel label2 = label(order.getUser().getName());
                label2.setBounds(170, yOffset, 120, 30);
                frame.getContentPane().add(label2);

                JLabel label3 = label(String.valueOf(order.getQty()));
                label3.setBounds(290, yOffset, 120, 30);
                frame.getContentPane().add(label3);

                JLabel label4 = label(String.valueOf(order.getPrice()));
                label4.setBounds(410, yOffset, 120, 30);
                frame.getContentPane().add(label4);
            }
        }

        frame.setVisible(true);
    }

    private JLabel label(String text) {
        JLabel label = Main.label(text);
        label.setBackground(Color.white);
        label.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        label.setOpaque(true);
        return label;
    }
}
