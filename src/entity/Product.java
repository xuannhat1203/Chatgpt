package entity;

import java.util.Scanner;

public class Product implements IApp {
    private String productId;
    private String productName;
    private float orderPrice;
    private float sellPrice;
    private String title;
    private String description;
    private int stock;
    private int categoryId;
    private int status;

    public Product() {}

    public Product(String productId, String productName, float orderPrice, float sellPrice, String title, String description, int stock, int categoryId, int status) {
        this.productId = productId;
        this.productName = productName;
        this.orderPrice = orderPrice;
        this.sellPrice = sellPrice;
        this.title = title;
        this.description = description;
        this.stock = stock;
        this.categoryId = categoryId;
        this.status = status;
    }

    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public float getOrderPrice() { return orderPrice; }
    public float getSellPrice() { return sellPrice; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getStock() { return stock; }
    public int getCategoryId() { return categoryId; }
    public int getStatus() { return status; }

    public void setProductId(String productId) { this.productId = productId; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setOrderPrice(float orderPrice) { this.orderPrice = orderPrice; }
    public void setSellPrice(float sellPrice) { this.sellPrice = sellPrice; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStock(int stock) { this.stock = stock; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public void setStatus(int status) { this.status = status; }

    private String validateStringInput(Scanner sc, String message, int minLength, int maxLength) {
        String input;
        while (true) {
            System.out.print(message);
            input = sc.nextLine().trim();
            if (input.length() >= minLength && input.length() <= maxLength) break;
            System.out.println("Nhập lại (từ " + minLength + " đến " + maxLength + " ký tự): ");
        }
        return input;
    }

    private int validateIntInput(Scanner sc, String message, int min, int max) {
        int value;
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                value = sc.nextInt();
                if (value >= min && value <= max) break;
            }
            System.out.println("Nhập lại (giá trị từ " + min + " đến " + max + "): ");
            sc.nextLine();
        }
        sc.nextLine();
        return value;
    }

    private float validateFloatInput(Scanner sc, String message, float minValue) {
        float value;
        while (true) {
            System.out.print(message);
            if (sc.hasNextFloat()) {
                value = sc.nextFloat();
                if (value > minValue) break;
            }
            System.out.println("Nhập lại (giá trị lớn hơn " + minValue + "): ");
            sc.nextLine();
        }
        sc.nextLine();
        return value;
    }

    @Override
    public void inputData() {
        try (Scanner sc = new Scanner(System.in)) {
            setProductId(validateStringInput(sc, "Product ID: ", 5, 5));
            setProductName(validateStringInput(sc, "Product Name: ", 10, 100));
            setOrderPrice(validateFloatInput(sc, "Order Price: ", 0));
            setSellPrice(validateFloatInput(sc, "Sell Price: ", (float) (orderPrice + orderPrice * INTEREST)));
            System.out.print("Title: ");
            setTitle(sc.nextLine());
            System.out.print("Description: ");
            setDescription(sc.nextLine());
            setStock(validateIntInput(sc, "Stock: ", 0, Integer.MAX_VALUE));
            setCategoryId(validateIntInput(sc, "Category ID: ", 1, Integer.MAX_VALUE));
            setStatus(validateIntInput(sc, "Status (1: Hoạt động, 0: Không hoạt động): ", 0, 1));
        }
    }
    @Override
    public void displayData() {
        System.out.println("\n--- Product Information ---");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Order Price: " + orderPrice);
        System.out.println("Sell Price: " + sellPrice);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Stock: " + stock);
        System.out.println("Category ID: " + categoryId);
        System.out.println("Status: " + (status == 1 ? "Hoạt động" : "Không hoạt động"));
    }
}
