import javax.swing.JFrame;
import java.awt.Color;

public class NormalUser extends User {

    public NormalUser(String name) {
        super(name);
        this.operations = new IOOperations[] {
                new ViewBooks(),
                new Search(),
                new PlaceOrder(),
                new BorrowBook(),
                new CalculateFine(),
                new ReturnBook(),
                new Exit()
        };
    }
    
    public NormalUser(String name, String email, String phonenumber, String password) {
        super(name, email, phonenumber, password);
        this.operations = new IOOperations[] {
                new ViewBooks(),
                new Search(),
                new PlaceOrder(),
                new BorrowBook(),
                new CalculateFine(),
                new ReturnBook(),
                new Exit()
        };
    }
    
    @Override
    public void menu(FileHandling database, User user) {
        
        String[] data = new String[7];
        data[0] = "View Books";
        data[1] = "Search";
        data[2] = "Place Order";
        data[3] = "Borrow Book";
        data[4] = "Calculate Fine";
        data[5] = "Return Book";
        data[6] = "Exit";
        
        JFrame frame = this.frame(data, database, user, "User Dashboard", Color.WHITE, Color.BLACK); 
        frame.setVisible(true);
    }
    
    public String toString() {
        return name + "<N/>" + email + "<N/>" + phonenumber + "<N/>" + password + "<N/>" + "Normal";
    }
}
