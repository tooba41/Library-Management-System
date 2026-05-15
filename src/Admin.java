import javax.swing.JFrame;
import java.awt.Color;

public class Admin extends User {
    
    public Admin(String name) {
        super(name);
        this.operations = new IOOperations[] {
                new ViewBooks(),
                new AddBook(),
                new DeleteBook(),
                new Search(),
                new DeleteAllData(),
                new ViewOrders(),
                new Exit()
        };
    }
    
    public Admin(String name, String email, String phonenumber, String password) {
        super(name, email, phonenumber, password);
        this.operations = new IOOperations[] {
                new ViewBooks(),
                new AddBook(),
                new DeleteBook(),
                new Search(),
                new DeleteAllData(),
                new ViewOrders(),
                new Exit()
        };
    }
    
    @Override
    public void menu(FileHandling database, User user) {
        String[] data = new String[7];
        data[0] = "View Books";
        data[1] = "Add Book";
        data[2] = "Delete Book";
        data[3] = "Search";
        data[4] = "Delete all data";
        data[5] = "View Orders";
        data[6] = "Exit";
        
        JFrame frame = this.frame(data, database, user, "Admin Dashboard", Color.WHITE, Color.BLACK); // Light gray background and red title color for Admin
        frame.setVisible(true);
    }
    
    public String toString() {
        return name + "<N/>" + email + "<N/>" + phonenumber + "<N/>" + password + "<N/>" + "Admin";
    }
}
