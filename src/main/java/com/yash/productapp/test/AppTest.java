package com.yash.productapp.test;

import com.yash.productapp.model.User;
import com.yash.productapp.model.Category;
import com.yash.productapp.model.Product;
import com.yash.productapp.service.UserService;
import com.yash.productapp.service.CategoryService;
import com.yash.productapp.service.ProductService;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;
import java.util.Scanner;

public class AppTest {
    public static void main(String[] args) {
        // Load Spring context
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        // Get service beans
        UserService userService = context.getBean("userService", UserService.class);
        CategoryService categoryService = context.getBean("categoryService", CategoryService.class);
        ProductService productService = context.getBean("productService", ProductService.class);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== Product Management Menu ======");
            System.out.println("1: Add User");
            System.out.println("2: List Users");
            System.out.println("3: Add Category");
            System.out.println("4: List Categories");
            System.out.println("5: Add Product");
            System.out.println("6: List Products");
            System.out.println("7: Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    User user = new User();
                    System.out.print("Enter username: ");
                    user.setUsername(scanner.next());
                    System.out.print("Enter email: ");
                    user.setEmail(scanner.next());
                    userService.addUser(user);
                    System.out.println("User added.");
                    break;

                case 2:
                    List<User> users = userService.listUsers();
                    users.forEach(u -> System.out.println(u.getId() + ": " + u.getUsername() + " (" + u.getEmail() + ")"));
                    break;

                case 3:
                    Category category = new Category();
                    System.out.print("Enter category name: ");
                    category.setName(scanner.next());
                    categoryService.addCategory(category);
                    System.out.println("Category added.");
                    break;

                case 4:
                    List<Category> categories = categoryService.listCategories();
                    categories.forEach(c -> System.out.println(c.getId() + ": " + c.getName()));
                    break;

                case 5:
                    Product product = new Product();
                    System.out.print("Enter product name: ");
                    product.setName(scanner.next());
                    System.out.print("Enter price: ");
                    product.setPrice(scanner.nextDouble());
                    System.out.print("Enter category ID: ");
                    long categoryId = scanner.nextLong();
                    productService.addProduct(product, categoryId);
                    System.out.println("Product added.");
                    break;

                case 6:
                    List<Product> products = productService.listProducts();
                    products.forEach(p -> System.out.println(
                            p.getId() + ": " + p.getName() +
                            " @ " + p.getPrice() +
                            " [" + p.getCategory().getName() + "]"));
                    break;

                case 7:
                    context.close();
                    scanner.close();
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
