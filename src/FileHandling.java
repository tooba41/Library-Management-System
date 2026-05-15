import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class FileHandling {

    private ArrayList<User> users;
    private ArrayList<String> usernames;
    private ArrayList<Book> books;
    private ArrayList<String> booknames;
    private ArrayList<Order> orders;
    private ArrayList<Borrowing> borrowings;

    private File usersfile = new File("C:\\Library Management System\\Data\\Users");
    private File booksfile = new File("C:\\Library Management System\\Data\\Books");
    private File ordersfile = new File("C:\\Library Management System\\Data\\Orders");
    private File borrowingsfile = new File("C:\\Library Management System\\Data\\Borrowings");
    private File folder = new File("C:\\Library Management System\\Data");

    public FileHandling() {
        if (!folder.exists()) {
            folder.mkdirs();
        }
        createFileIfNotExists(usersfile);
        createFileIfNotExists(booksfile);
        createFileIfNotExists(ordersfile);
        createFileIfNotExists(borrowingsfile);

        users = new ArrayList<>();
        usernames = new ArrayList<>();
        books = new ArrayList<>();
        booknames = new ArrayList<>();
        orders = new ArrayList<>();
        borrowings = new ArrayList<>();

        getUsers();
        getBooks();
        getOrders();
        getBorrowings();
    }

    private void createFileIfNotExists(File file) {
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                System.err.println("Error creating file: " + file.getName());
            }
        }
    }

    public void addUser(User s) {
        users.add(s);
        usernames.add(s.getName());
        saveUsers();
    }

    public int login(String phonenumber, String email, String password) {
        for (User s : users) {
            if (s.getPhoneNumber().equals(phonenumber) && s.getEmail().equals(email) && s.getPassword().equals(password)) {
                return users.indexOf(s);
            }
        }
        return -1;
    }

    public User getUser(int n) {
        return users.get(n);
    }

    public void addBook(Book book) {
        books.add(book);
        booknames.add(book.getName());
        saveBooks();
    }

    private void getUsers() {
        String text1 = readFile(usersfile);
        if (!text1.isEmpty()) {
            String[] a1 = text1.split("<NewUser/>");
            for (String s : a1) {
                String[] a2 = s.split("<N/>");
                if (a2.length >= 5 && a2[4].equals("Admin")) {
                    User user = new Admin(a2[0], a2[1], a2[2], a2[3]);
                    users.add(user);
                    usernames.add(user.getName());
                } else if (a2.length >= 4) {
                    User user = new NormalUser(a2[0], a2[1], a2[2], a2[3]);
                    users.add(user);
                    usernames.add(user.getName());
                }
            }
        }
    }

    private String readFile(File file) {
        StringBuilder text1 = new StringBuilder();
        try (BufferedReader br1 = new BufferedReader(new FileReader(file))) {
            String s1;
            while ((s1 = br1.readLine()) != null) {
                text1.append(s1);
            }
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return text1.toString();
    }

    private void saveUsers() {
        StringBuilder text1 = new StringBuilder();
        for (User user : users) {
            text1.append(user.toString()).append("<NewUser/>\n");
        }
        saveToFile(usersfile, text1.toString());
    }

    private void saveToFile(File file, String content) {
        try (PrintWriter pw = new PrintWriter(file)) {
            pw.print(content);
        } catch (Exception e) {
            System.err.println(e.toString());
        }
    }

    private void saveBooks() {
        StringBuilder text1 = new StringBuilder();
        for (Book book : books) {
            text1.append(book.toString2()).append("<NewBook/>\n");
        }
        saveToFile(booksfile, text1.toString());
    }

    private void getBooks() {
        String text1 = readFile(booksfile);
        if (!text1.isEmpty()) {
            String[] a1 = text1.split("<NewBook/>");
            for (String s : a1) {
                Book book = parseBook(s);
                books.add(book);
                booknames.add(book.getName());
            }
        }
    }

    public Book parseBook(String s) {
        String[] a = s.split("<N/>");
        if (a.length >= 7) {
            Book book = new Book();
            book.setName(a[0]);
            book.setAuthor(a[1]);
            book.setPublisher(a[2]);
            book.setAdress(a[3]);
            book.setQty(Integer.parseInt(a[4]));
            book.setPrice(Double.parseDouble(a[5]));
            book.setBrwcopies(Integer.parseInt(a[6]));
            return book;
        }
        return null;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    public int getBook(String bookname) {
        for (Book book : books) {
            if (book.getName().equals(bookname)) {
                return books.indexOf(book);
            }
        }
        return -1;
    }

    public Book getBook(int i) {
        return books.get(i);
    }

    public void deleteBook(int i) {
        books.remove(i);
        booknames.remove(i);
        saveBooks();
    }

    private void getOrders() {
        String text1 = readFile(ordersfile);
        if (!text1.isEmpty()) {
            String[] a1 = text1.split("<NewOrder/>");
            for (String s : a1) {
                Order order = parseOrder(s);
                orders.add(order);
            }
        }
    }

    private Order parseOrder(String s) {
        String[] a = s.split("<N/>");
        if (a.length >= 4) {
            return new Order(books.get(getBook(a[0])), getUserByName(a[1]), Double.parseDouble(a[2]), Integer.parseInt(a[3]));
        }
        return null;
    }

    private void saveOrders() {
        StringBuilder text1 = new StringBuilder();
        for (Order order : orders) {
            text1.append(order.toString2()).append("<NewOrder/>\n");
        }
        saveToFile(ordersfile, text1.toString());
    }

    private User getUserByName(String name) {
        for (User user : users) {
            if (user.getName().equals(name)) {
                return user;
            }
        }
        return new NormalUser("");  
    }

    private void getBorrowings() {
        String text1 = readFile(borrowingsfile);
        if (!text1.isEmpty()) {
            String[] a1 = text1.split("<NewBorrowing/>");
            for (String s : a1) {
                Borrowing borrowing = parseBorrowing(s);
                borrowings.add(borrowing);
            }
        }
    }

    private Borrowing parseBorrowing(String s) {
        String[] a = s.split("<N/>");
        if (a.length >= 5) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate start = LocalDate.parse(a[0], formatter);
            LocalDate finish = LocalDate.parse(a[1], formatter);
            Book book = getBook(getBook(a[3]));
            User user = getUserByName(a[4]);
            return new Borrowing(start, finish, book, user);
        }
        return null;
    }

    private void saveBorrowings() {
        StringBuilder text1 = new StringBuilder();
        for (Borrowing borrowing : borrowings) {
            text1.append(borrowing.toString2()).append("<NewBorrowing/>\n");
        }
        saveToFile(borrowingsfile, text1.toString());
    }

    public void borrowBook(Borrowing brw, Book book, int bookindex) {
        borrowings.add(brw);
        books.set(bookindex, book);
        saveBorrowings();
        saveBooks();
    }

    public ArrayList<Borrowing> getBrws() {
        return borrowings;
    }

    public void returnBook(Borrowing b, Book book, int bookindex) {
        borrowings.remove(b);
        books.set(bookindex, book);
        saveBorrowings();
        saveBooks();
    }

    public Order[] getUserOrders(User user) {
        return orders.stream()
            .filter(order -> order.getUser().equals(user))
            .toArray(Order[]::new);
    }

    public void addOrder(Order order, Book book, int bookIndex) {
        orders.add(order);
        books.set(bookIndex, book);
        saveOrders();
        saveBooks();
    }

    public Order[] getAllOrders() {
        return orders.toArray(new Order[0]);
    }

    public boolean userExists(String string) {
        return usernames.contains(string);
    }

    public void AddUser(User user) {
        users.add(user);
        usernames.add(user.getName());
        saveUsers();
    }

    

    public void deleteAllData() {
        users.clear();
        books.clear();
        orders.clear();
        borrowings.clear();
        saveUsers();
        saveBooks();
        saveOrders();
        saveBorrowings();
    }
}
