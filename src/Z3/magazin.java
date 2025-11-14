package Z3;

import java.util.*;

enum Category {
    ELECTRONICS,
    CLOTHING,
    BOOKS,
    SPORTS
}

enum OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED
}

class Product {
    private String name;
    private Category category;
    private double price;

    public Product(String name, Category category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (" + category + ") - $" + price;
    }
}

class User {
    private String login;
    private String password;
    private boolean authenticated;

    public User(String login, String password) {
        this.login = login;
        this.password = password;
        this.authenticated = false;
    }

    public boolean authenticate(String login, String password) {
        authenticated = this.login.equals(login) && this.password.equals(password);
        return authenticated;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }
}

class ShoppingCart {
    private List<Product> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    public void addProduct(Product product) {
        items.add(product);
    }

    public void removeProduct(Product product) {
        items.remove(product);
    }

    public List<Product> getItems() {
        return items;
    }

    public double getTotalPrice() {
        return items.stream().mapToDouble(Product::getPrice).sum();
    }

    public void clear() {
        items.clear();
    }
}

class Order {
    private static int nextId = 1;

    private int id;
    private List<Product> items;
    private double totalPrice;
    private OrderStatus status;

    public Order(List<Product> items, double totalPrice) {
        this.id = nextId++;
        this.items = new ArrayList<>(items);
        this.totalPrice = totalPrice;
        this.status = OrderStatus.PENDING;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order #" + id + " (" + status + "): " + items.size() + " items, Total: $" + totalPrice;
    }
}

public class magazin {
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser;
    private static ShoppingCart cart = new ShoppingCart();
    private static List<Order> orders = new ArrayList<>();

    private static Map<Category, List<Product>> catalog = new HashMap<>();

    static {
        catalog.put(Category.ELECTRONICS, Arrays.asList(
                new Product("Айфон 77 PRO", Category.ELECTRONICS, 699.99),
                new Product("Ноутбук ASUS", Category.ELECTRONICS, 1299.99),
                new Product("Наушники Marshall", Category.ELECTRONICS, 199.99)
        ));

        catalog.put(Category.CLOTHING, Arrays.asList(
                new Product("Куртка", Category.CLOTHING, 59.99),
                new Product("Джинсы", Category.CLOTHING, 29.99),
                new Product("Ветровка", Category.CLOTHING, 49.99)
        ));

        catalog.put(Category.BOOKS, Arrays.asList(
                new Product("1984", Category.BOOKS, 9.99),
                new Product("451 градус по фаренгейту", Category.BOOKS, 9.99),
                new Product("Преступление и наказание", Category.BOOKS, 19.99)
        ));

        catalog.put(Category.SPORTS, Arrays.asList(
                new Product("Футбольный мяч", Category.SPORTS, 4.99),
                new Product("Эспандер", Category.SPORTS, 9.99),
                new Product("Лыжи", Category.SPORTS, 19.99)
        ));

        currentUser = new User("12345", "12345");
    }

    public static void main(String[] args) {
        System.out.println("Добро пожаловать в интернет-магазин!");

        if (!authenticateUser()) {
            System.out.println("Ошибка аутентификации. Программа завершена.");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
            System.out.println("1. Просмотр каталогов товаров");
            System.out.println("2. Просмотр товаров определенного каталога");
            System.out.println("3. Добавить товар в корзину");
            System.out.println("4. Просмотр корзины");
            System.out.println("5. Оформить заказ");
            System.out.println("6. Просмотр истории заказов");
            System.out.println("0. Выход");
            System.out.print("Выберите опцию: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewCatalogs();
                    break;
                case 2:
                    viewProductsByCategory();
                    break;
                case 3:
                    addToCart();
                    break;
                case 4:
                    viewCart();
                    break;
                case 5:
                    checkout();
                    break;
                case 6:
                    viewOrderHistory();
                    break;
                case 0:
                    running = false;
                    System.out.println("Спасибо за посещение нашего магазина!");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private static boolean authenticateUser() {
        System.out.print("Введите логин: ");
        String login = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();

        return currentUser.authenticate(login, password);
    }

    private static void viewCatalogs() {
        System.out.println("\n=== КАТАЛОГИ ТОВАРОВ ===");
        for (Category category : Category.values()) {
            System.out.println("- " + category);
        }
    }

    private static void viewProductsByCategory() {
        System.out.println("\n=== ВЫБОР КАТЕГОРИИ ===");
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        System.out.print("Выберите категорию: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice < 1 || choice > categories.length) {
            System.out.println("Неверный выбор категории.");
            return;
        }

        Category selectedCategory = categories[choice - 1];
        List<Product> products = catalog.get(selectedCategory);

        System.out.println("\n=== ТОВАРЫ В КАТЕГОРИИ " + selectedCategory + " ===");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i));
        }
    }

    private static void addToCart() {
        System.out.println("\n=== ДОБАВЛЕНИЕ ТОВАРА В КОРЗИНУ ===");
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        System.out.print("Выберите категорию: ");
        int categoryChoice = scanner.nextInt();
        scanner.nextLine();

        if (categoryChoice < 1 || categoryChoice > categories.length) {
            System.out.println("Неверный выбор категории.");
            return;
        }

        Category selectedCategory = categories[categoryChoice - 1];
        List<Product> products = catalog.get(selectedCategory);

        System.out.println("\nВыберите товар:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i));
        }

        System.out.print("Введите номер товара: ");
        int productChoice = scanner.nextInt();
        scanner.nextLine();

        if (productChoice < 1 || productChoice > products.size()) {
            System.out.println("Неверный выбор товара.");
            return;
        }

        Product selectedProduct = products.get(productChoice - 1);
        cart.addProduct(selectedProduct);
        System.out.println("Товар '" + selectedProduct.getName() + "' добавлен в корзину.");
    }

    private static void viewCart() {
        List<Product> items = cart.getItems();

        System.out.println("\n=== ВАША КОРЗИНА ===");
        if (items.isEmpty()) {
            System.out.println("Корзина пуста.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.println((i + 1) + ". " + items.get(i));
            }
            System.out.println("Общая сумма: $" + cart.getTotalPrice());
        }
    }

    private static void checkout() {
        List<Product> items = cart.getItems();

        if (items.isEmpty()) {
            System.out.println("Корзина пуста. Нечего оформлять.");
            return;
        }

        System.out.println("\n=== ОФОРМЛЕНИЕ ЗАКАЗА ===");
        viewCart();

        System.out.print("Подтвердить покупку? (y/n): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("y")) {
            Order order = new Order(items, cart.getTotalPrice());
            order.setStatus(OrderStatus.CONFIRMED);
            orders.add(order);
            cart.clear();
            System.out.println("Заказ успешно оформлен!");
            System.out.println(order);
        } else {
            System.out.println("Покупка отменена.");
        }
    }

    private static void viewOrderHistory() {
        System.out.println("\n=== ИСТОРИЯ ЗАКАЗОВ ===");
        if (orders.isEmpty()) {
            System.out.println("У вас нет заказов.");
        } else {
            for (Order order : orders) {
                System.out.println(order);
            }
        }
    }
}
