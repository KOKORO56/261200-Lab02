////660610813 Khirakon Punrattanachat
//public class Book {
//    String title;
//    String author;
//    double price;
//
//    // No-argument constructor: เรียกใช้ constructor แบบมีพารามิเตอร์
//    public Book() {
//        this("Unknown", "Unknown", 0.0);
//    }
//
//    // Parameterized constructor
//    public Book(String title, String author, double price) {
//        this.title = title;
//        this.author = author;
//        this.price = price;
//    }
//
//    public String getDetails() {
//        return "Title: " + this.title
//                + ", Author: " + this.author
//                + ", Price: " + this.price;
//    }
//
//    public void updatePrice(double newPrice) {
//        if (newPrice < 0) {
//            System.out.println("Invalid price: price cannot be negative.");
//            return; // ไม่เปลี่ยนราคา
//        }
//        this.price = newPrice;
//    }
//}

//660610813 Khirakon Punrattanachat
public class Book {
    String title;
    String author;
    double price;

    // No-argument constructor: เรียกใช้ constructor แบบมีพารามิเตอร์
    public Book() {
        this("Unknown", "Unknown", 0.0);
    }

    // Parameterized constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title
                + ", Author: " + this.author
                + ", Price: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice < 0) {
            System.out.println("Invalid price: price cannot be negative.");
            return; // ไม่เปลี่ยนราคา
        }
        this.price = newPrice;
    }

    // ลดราคาตามเปอร์เซ็นต์ (ต้องมากกว่า 0 และน้อยกว่า 100)
    public void applyDiscount(double discount) {
        if (discount <= 0 || discount >= 100) {
            System.out.println("Invalid discount: " + discount + "%. Discount must be greater than 0 and less than 100.");
            return; // ไม่เปลี่ยนราคา
        }
        this.price = this.price - (this.price * discount / 100);
        System.out.println("Discount " + discount + "% applied. New price: " + this.price);
    }
}