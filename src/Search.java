
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Search implements IOOperations {

	@Override
	public void oper(FileHandling database, User user) {
		
		JFrame frame = Main.frame(500, 210);
		frame.setLayout(null);  
		
		JLabel title = Main.label("Search");
		title.setBounds(60, 20, 400, 70);  
		frame.getContentPane().add(title);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);  
		panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
		panel.setBackground(null);
		panel.setBounds(20, 60, 360, 120);  
		
		JLabel label = Main.label("Book Name:");
		label.setBounds(30, 20, 150, 30);
		JTextField name = Main.textfield();
		name.setBounds(160, 20, 200, 30);  
		
		JButton search = Main.button("Search");
		search.setBounds(30, 70, 150, 40); 
		JButton cancel = Main.button("Cancel");
		cancel.setBounds(230, 70, 150, 40);  
		
		panel.add(label);
		panel.add(name);
		panel.add(search);
		panel.add(cancel);
		frame.getContentPane().add(panel);
		
		
		search.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				if (name.getText().toString().matches("")) {
					JOptionPane.showMessageDialog(new JFrame(), "Book name cannot be empty!");
					return;
				}
				int i = database.getBook(name.getText().toString());
				if (i > -1) {
					JOptionPane.showMessageDialog(new JFrame(), database.getBook(i).toString());
					frame.dispose();
				} else {
					JOptionPane.showMessageDialog(new JFrame(), "Book doesn't exist!");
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
