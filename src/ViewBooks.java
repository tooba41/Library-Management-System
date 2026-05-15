import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ViewBooks implements IOOperations {

    @Override
    public void oper(FileHandling database, User user) {
        int rows = database.getAllBooks().size() + 1; 
        int height = rows * 60 + 100;

        JFrame frame = Main.frame(1000, height); 

        JLabel title = Main.label("View Books");
        title.setFont(title.getFont().deriveFont(24f)); 
        title.setBounds(400, 10, 200, 40);
        frame.getContentPane().add(title);

        String[] row1 = new String[]{"Name", "Author", "Publisher", "CLA", "Qty", "Price", "Brw cps"};
        int yOffset = 60; 
        int xOffset = 40; 
        int columnWidth = 120; 
        int columnHeight = 40; 

    
        for (int i = 0; i < row1.length; i++) {
            JLabel label = label(row1[i]);
            label.setBounds(xOffset + (i * columnWidth), yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label);
        }

        
        for (Book b : database.getAllBooks()) {
            yOffset += 50; 

            JLabel label1 = label(b.getName());
            label1.setBounds(xOffset, yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label1);

            JLabel label2 = label(b.getAuthor());
            label2.setBounds(xOffset + columnWidth, yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label2);

            JLabel label3 = label(b.getPublisher());
            label3.setBounds(xOffset + 2 * columnWidth, yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label3);

            JLabel label4 = label(b.getAdress());
            label4.setBounds(xOffset + 3 * columnWidth, yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label4);

            JLabel label5 = label(String.valueOf(b.getQty()));
            label5.setBounds(xOffset + 4 * columnWidth, yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label5);

            JLabel label6 = label(String.valueOf(b.getPrice()));
            label6.setBounds(xOffset + 5 * columnWidth, yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label6);

            JLabel label7 = label(String.valueOf(b.getBrwcopies()));
            label7.setBounds(xOffset + 6 * columnWidth, yOffset, columnWidth, columnHeight);
            frame.getContentPane().add(label7);
        }

        frame.setVisible(true);
    }

    private JLabel label(String text) {
        JLabel label = Main.label(text);
        label.setBackground(Color.white);
        label.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        label.setOpaque(true);
        label.setHorizontalAlignment(JLabel.CENTER); 
        return label;
    }
}
