//public class Main {
//    public static void main(String[] args) {
//        Book unknownBook = new Book();
//        System.out.println(unknownBook.getDetails());
//
//        Book hp1Book = new Book("Harry Potter and the Philosopher's Stone", "J.K. Rowling", 350.00);
//        System.out.println(hp1Book.getDetails());
//
//        hp1Book.updatePrice(32000.00);
//        System.out.println(hp1Book.getDetails());
//
//        hp1Book.updatePrice(-50); // ทดสอบราคาติดลบ
//        System.out.println(hp1Book.getDetails());
//    }
//}

public class Main {
    public static void main(String[] args) {
        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());

        Book hp1Book = new Book("Harry Potter and the Philosopher's Stone", "J.K. Rowling", 350.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.updatePrice(32000.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.updatePrice(-50); // ทดสอบราคาติดลบ
        System.out.println(hp1Book.getDetails());

        // ทดสอบ applyDiscount
        Book myBook = new Book("Java Basics", "Navadon", 1000.00);
        System.out.println(myBook.getDetails());

        myBook.applyDiscount(-20);    // ไม่ถูกต้อง
        myBook.applyDiscount(0);      // ไม่ถูกต้อง
        myBook.applyDiscount(0.5);    // ถูกต้อง
        myBook.applyDiscount(25.00);  // ถูกต้อง
        myBook.applyDiscount(50);     // ถูกต้อง
        myBook.applyDiscount(100.00); // ไม่ถูกต้อง
        myBook.applyDiscount(150);    // ไม่ถูกต้อง

        System.out.println(myBook.getDetails());
    }
}