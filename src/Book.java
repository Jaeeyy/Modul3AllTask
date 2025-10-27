public class Book {
    public static final double Discount = 0.1;
    private String title;
    private String author;
    private double price;
    private int stock;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    Book(String title, String author, double price, int stock) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
        System.out.println("Discounted Price: $" + PriceDiscount());
        System.out.println("Stock: " + stock + " copies");
    }

    private double PriceDiscount() {
        return price * Discount;
    }

    public void adjustStock(int amount) {
        stock += amount;
        System.out.println("Stock adjusted. New stock: " + stock + " copies");
        System.out.println("Current Stock: " + stock + " copies");
    }

}


