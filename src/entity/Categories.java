package entity;

import java.util.Scanner;

public class Categories implements IApp {
    private static final Scanner sc = new Scanner(System.in);
    private static int autoIncrementId = 1;

    private final int categoryId; // Không cần setter
    private String categoryName;
    private int priority;
    private String description;
    private boolean status;

    public Categories() {
        this.categoryId = autoIncrementId++;
    }

    public Categories(String categoryName, int priority, String description, boolean status) {
        this.categoryId = autoIncrementId++;
        this.categoryName = categoryName;
        this.priority = priority;
        this.description = description;
        this.status = status;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public boolean isStatus() {
        return status;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public void inputData() {
        System.out.print("Nhập tên danh mục (6-50 ký tự): ");
        while (true) {
            categoryName = sc.nextLine().trim();
            if (categoryName.length() >= 6 && categoryName.length() <= 50) break;
            System.out.print("Tên không hợp lệ, nhập lại: ");
        }

        System.out.print("Nhập độ ưu tiên: ");
        while (!sc.hasNextInt()) {
            System.out.print("Vui lòng nhập số nguyên: ");
            sc.next();
        }
        priority = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập mô tả (tối đa 255 ký tự): ");
        while (true) {
            description = sc.nextLine().trim();
            if (description.length() <= 255) break;
            System.out.print("Mô tả quá dài, nhập lại: ");
        }

        System.out.print("Nhập trạng thái (true/false): ");
        while (!sc.hasNextBoolean()) {
            System.out.print("Chỉ nhập true hoặc false: ");
            sc.next();
        }
        status = sc.nextBoolean();
    }

    @Override
    public void displayData() {
        System.out.println("CategoryId: " + categoryId);
        System.out.println("CategoryName: " + categoryName);
        System.out.println("Priority: " + priority);
        System.out.println("Description: " + description);
        System.out.println("Status: " + (status ? "Hoạt động" : "Không hoạt động"));
    }
}
