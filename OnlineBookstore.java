import java.util.Scanner;

class Book {
    int id;
    String title;
    double price;
    int quantity;

    Book(int id, String title, double price, int quantity) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.quantity = quantity;
    }

    void displayBook() {
        System.out.println(id + "\t" + title + "\t₹" + price + "\t" + quantity);
    }
}

public class OnlineBookstore {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book[] books = new Book[10]; // Maximum 10 books

        // Initial books
        books[0] = new Book(1, "Java Programming", 450, 10);
        books[1] = new Book(2, "Python Basics", 350, 8);
        books[2] = new Book(3, "Data Structures", 500, 5);

        int count = 3; // Current number of books

        int choice;

        do {
            System.out.println("\n===== ONLINE BOOK STORE =====");
            System.out.println("1. List Books");
            System.out.println("2. Buy Book");
            System.out.println("3. Manage Inventory");
            System.out.println("4. Add New Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nID\tTITLE\t\tPRICE\tQUANTITY");

                    for (int i = 0; i < count; i++) {
                        books[i].displayBook();
                    }
                    break;

                case 2:
                    System.out.print("Enter Book ID to buy: ");
                    int buyId = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {

                        if (books[i].id == buyId) {
                            found = true;

                            System.out.print("Enter quantity: ");
                            int qty = sc.nextInt();

                            if (qty <= books[i].quantity) {

                                double total = qty * books[i].price;

                                books[i].quantity -= qty;

                                System.out.println("Book purchased successfully!");
                                System.out.println("Total Amount = ₹" + total);

                            } else {
                                System.out.println("Not enough stock available.");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Book not found.");
                    }

                    break;

                case 3:
                    System.out.print("Enter Book ID to update stock: ");
                    int stockId = sc.nextInt();

                    boolean stockFound = false;

                    for (int i = 0; i < count; i++) {

                        if (books[i].id == stockId) {

                            stockFound = true;

                            System.out.print("Enter quantity to add: ");
                            int addQty = sc.nextInt();

                            books[i].quantity += addQty;

                            System.out.println("Inventory updated successfully.");
                        }
                    }

                    if (!stockFound) {
                        System.out.println("Book not found.");
                    }

                    break;

                case 4:

                    if (count < books.length) {

                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Book Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        books[count] = new Book(id, title, price, quantity);

                        count++;

                        System.out.println("New book added successfully!");

                    } else {
                        System.out.println("Book storage is full.");
                    }

                    break;

                case 5:
                    System.out.println("Thank you for using Online Book Store.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}