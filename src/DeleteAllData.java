
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DeleteAllData implements IOOperations {

    @SuppressWarnings("unused")
    @Override
    public void oper(FileHandling database, User user) {

        JFrame frame = Main.frame(600, 150);
        frame.setLayout(null);

       
        JLabel title = Main.label("Are you sure that you want to delete all data?");
        title.setBounds(100, 10, 400, 30);  
        frame.getContentPane().add(title);

       
        JPanel panel = new JPanel();
        panel.setLayout(null);  
        panel.setBounds(50, 50, 500, 50);  
        panel.setBackground(null);

       
        JButton del = Main.button("Continue");
        del.setBounds(80, 10, 150, 30);  
        JButton cancel = Main.button("Cancel");
        cancel.setBounds(250, 10, 150, 30);  

        
        panel.add(del);
        panel.add(cancel);

        del.addActionListener(e -> {
            database.deleteAllData();
            frame.dispose();
            new Exit().oper(database, user);
        });

        
        cancel.addActionListener(e -> {
            frame.dispose();
            user.menu(database, user);
        });

        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }
}
