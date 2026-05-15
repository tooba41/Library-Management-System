
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DeleteBook implements IOOperations {

    @SuppressWarnings("unused")
    @Override
    public void oper(FileHandling database, User user) {

       
        JFrame frame = Main.frame(400, 210);
        frame.setLayout(null);  

        JLabel title = Main.label("Delete book");
        title.setBounds(150, 10, 150, 30);  
        frame.getContentPane().add(title);

       
        JPanel panel = new JPanel();
        panel.setLayout(null);  
        panel.setBounds(50, 50, 300, 100);  
        panel.setBackground(null);

        JLabel label = Main.label("Book Name:");
        label.setBounds(10, 20, 120, 25); 
        JTextField name = Main.textfield();
        name.setBounds(150, 20, 150, 25); 

     
        JButton delete = Main.button("Delete Book");
        delete.setBounds(20, 60, 120, 30);  
        JButton cancel = Main.button("Cancel");
        cancel.setBounds(150, 60, 120, 30); 

       
        panel.add(label);
        panel.add(name);
        panel.add(delete);
        panel.add(cancel);

        
        delete.addActionListener(e -> {
            if (name.getText().toString().matches("")) {
                JOptionPane.showMessageDialog(new JFrame(), "Book name cannot be empty!");
                return;
            }
            int i = database.getBook(name.getText().toString());
            if (i > -1) {
                database.deleteBook(i);
                JOptionPane.showMessageDialog(new JFrame(), "Book deleted successfully!");
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(new JFrame(), "Book doesn't exist!");
            }
        });

      
        cancel.addActionListener(e -> frame.dispose());

        
        frame.getContentPane().add(panel);

        frame.setVisible(true);
    }
}
