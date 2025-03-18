package presentation;

import entity.Product;
import entity.Categories;

import java.util.*;

public class ShopManagement {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Product> products = new ArrayList<>();
    private static final List<Categories> categories = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n*************** SHOP MENU ***************");
            System.out.println("1. Quản lý danh mục");
            System.out.println("2. Quản lý sản phẩm");
            System.out.println("3. Thoát");
            System.out.print("Chọn chức năng: ");
            int choice = getIntInput();

            switch (choice) {
                case 1 -> categoryManagement();
                case 2 -> productManagement();
                case 3 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại.");
            }
        }
    }

    private static void categoryManagement() {
        while (true) {
            System.out.println("\n********** CATEGORY MANAGEMENT **********");
            System.out.println("1. Danh sách danh mục");
            System.out.println("2. Thêm danh mục");
            System.out.println("3. Cập nhật danh mục");
            System.out.println("4. Xóa danh mục");
            System.out.println("5. Tìm danh mục");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");
            int choice = getIntInput();

            switch (choice) {
                case 1 -> displayCategories();
                case 2 -> addCategory();
                case 3 -> updateCategory();
                case 4 -> deleteCategory();
                case 5 -> findCategory();
                case 6 -> {
                    System.out.println("Quay lại menu chính.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    private static void displayCategories() {
        if (categories.isEmpty()) {
            System.out.println("Không có danh mục nào.");
        } else {
            categories.forEach(Categories::displayData);
        }
    }

    private static void addCategory() {
        Categories category = new Categories();
        category.inputData();
        categories.add(category);
        System.out.println("Thêm danh mục thành công!");
    }

    private static void updateCategory() {
        System.out.print("Nhập tên danh mục muốn cập nhật: ");
        String name = scanner.nextLine();
        Optional<Categories> category = categories.stream()
                .filter(c -> c.getCategoryName().equalsIgnoreCase(name))
                .findFirst();

        if (category.isPresent()) {
            category.get().inputData();
            System.out.println("Cập nhật danh mục thành công!");
        } else {
            System.out.println("Danh mục không tồn tại.");
        }
    }

    private static void deleteCategory() {
        System.out.print("Nhập tên danh mục muốn xóa: ");
        String name = scanner.nextLine();
        categories.removeIf(c -> c.getCategoryName().equalsIgnoreCase(name));
        System.out.println("Xóa danh mục thành công!");
    }

    private static void findCategory() {
        System.out.print("Nhập tên danh mục tìm kiếm: ");
        String name = scanner.nextLine();
        categories.stream()
                .filter(c -> c.getCategoryName().equalsIgnoreCase(name))
                .forEach(Categories::displayData);
    }

    private static void productManagement() {
        while (true) {
            System.out.println("\n********** PRODUCT MANAGEMENT **********");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm sản phẩm");
            System.out.println("6. Lọc sản phẩm theo giá");
            System.out.println("7. Sắp xếp theo giá");
            System.out.println("8. Bán sản phẩm");
            System.out.println("9. Thống kê sản phẩm theo danh mục");
            System.out.println("10. Thoát");
            System.out.print("Chọn chức năng: ");
            int choice = getIntInput();

            switch (choice) {
                case 1 -> displayProducts();
                case 2 -> addProduct();
                case 3 -> updateProduct();
                case 4 -> deleteProduct();
                case 5 -> findProduct();
                case 6 -> filterProductsByPrice();
                case 7 -> sortProductsByPrice();
                case 8 -> sellProduct();
                case 9 -> displayCategoryStatistics();
                case 10 -> {
                    System.out.println("Quay lại menu chính.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    private static void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Không có sản phẩm nào.");
        } else {
            products.forEach(Product::displayData);
        }
    }

    private static void addProduct() {
        Product product = new Product();
        product.inputData();
        products.add(product);
        System.out.println("Thêm sản phẩm thành công!");
    }

    private static void updateProduct() {
        System.out.print("Nhập tên sản phẩm cần cập nhật: ");
        String name = scanner.nextLine();
        Optional<Product> product = products.stream()
                .filter(p -> p.getProductName().equalsIgnoreCase(name))
                .findFirst();

        if (product.isPresent()) {
            product.get().inputData();
            System.out.println("Cập nhật sản phẩm thành công!");
        } else {
            System.out.println("Không tìm thấy sản phẩm.");
        }
    }

    private static void deleteProduct() {
        System.out.print("Nhập tên sản phẩm muốn xóa: ");
        String name = scanner.nextLine();
        products.removeIf(p -> p.getProductName().equalsIgnoreCase(name));
        System.out.println("Xóa sản phẩm thành công!");
    }

    private static void findProduct() {
        System.out.print("Nhập tên sản phẩm tìm kiếm: ");
        String name = scanner.nextLine();
        products.stream()
                .filter(p -> p.getProductName().equalsIgnoreCase(name))
                .forEach(Product::displayData);
    }

    private static void filterProductsByPrice() {
        System.out.print("Nhập giá thấp nhất: ");
        float min = getFloatInput();
        System.out.print("Nhập giá cao nhất: ");
        float max = getFloatInput();
        products.stream()
                .filter(p -> p.getSellPrice() >= min && p.getSellPrice() <= max)
                .forEach(Product::displayData);
    }

    private static void sortProductsByPrice() {
        products.sort(Comparator.comparingDouble(Product::getSellPrice));
        System.out.println("Sắp xếp sản phẩm thành công!");
    }

    private static void sellProduct() {
        System.out.print("Nhập mã sản phẩm muốn bán: ");
        String id = scanner.nextLine();
        System.out.print("Nhập số lượng: ");
        int quantity = getIntInput();
        products.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(id))
                .findFirst()
                .ifPresentOrElse(
                        p -> {
                            if (p.getStock() >= quantity) {
                                p.setStock(p.getStock() - quantity);
                                System.out.println("Bán sản phẩm thành công!");
                            } else {
                                System.out.println("Số lượng không đủ!");
                            }
                        },
                        () -> System.out.println("Không tìm thấy sản phẩm.")
                );
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) scanner.next();
        return scanner.nextInt();
    }

    private static float getFloatInput() {
        while (!scanner.hasNextFloat()) scanner.next();
        return scanner.nextFloat();
    }
    public static void displayCategoryStatistics() {
        System.out.println("********** THỐNG KÊ SỐ LƯỢNG SẢN PHẨM THEO DANH MỤC **********");

        for (Categories category : categories) {
            if (category != null) {
                int count = 0;
                for (Product product : products) {
                    if (product != null && Objects.equals(product.getCategoryId(), category.getCategoryId())) {
                        count++;
                    }
                }
                System.out.println("Danh mục: " + category.getCategoryName() + " - Số lượng sản phẩm: " + count);
            }
        }
    }

}
