import java.util.*;


abstract class ShopItem {
    String name;
    float rate;

    public ShopItem(String name, float rate) {
        this.name = name;
        this.rate = rate;
    }

    
    public abstract void displayItem();
}

class CartItem {
    ShopItem item;
    float quantity;

    public CartItem(ShopItem item, float quantity) {
        this.item = item;
        this.quantity = quantity;
    }
}


class Dals extends ShopItem {
    public Dals(String name, float rate) {
        super(name, rate);
    }

    @Override
    public void displayItem() {
        System.out.println("Dal: " + name + ", Rate: Rs. " + rate + " per kg");
    }
}

class Atta extends ShopItem {
    public Atta(String name, float rate) {
        super(name, rate);
    }

    @Override
    public void displayItem() {
        System.out.println("Atta: " + name + ", Rate: Rs. " + rate + " per kg");
    }
}

class Snacks extends ShopItem {
    public Snacks(String name, float rate) {
        super(name, rate);
    }

    @Override
    public void displayItem() {
        System.out.println("Snack: " + name + ", Rate: Rs. " + rate);
    }
}

class Drinks extends ShopItem {
    public Drinks(String name, float rate) {
        super(name, rate);
    }

    @Override
    public void displayItem() {
        System.out.println("Drink: " + name + ", Rate: Rs. " + rate + " per liter");
    }
}

class Spices extends ShopItem {
    public Spices(String name, float rate) {
        super(name, rate);
    }

    @Override
    public void displayItem() {
        System.out.println("Spice: " + name + ", Rate: Rs. " + rate + " per kg");
    }
}

public class GroceryShop {
    private Scanner sc = new Scanner(System.in);
    
    private static float accountBalance = 50000;
    private List<CartItem> cart = new ArrayList<>();
    private float total = 0;
    private Map<String, String> users = new HashMap<>(); 
    private List<String> registeredUsernames = new ArrayList<>(); 
    
    private String name = null, password = null, mobileNumber = null, address = null;
    private boolean isRegistered = false, isLoggedIn = false;

    public void registerUser() {
        System.out.print("New Username: ");
        String username = sc.nextLine();
        
        
        if (registeredUsernames.contains(username)) {
            System.out.println("Username already taken. Please choose a different one.");
            return;
        }

        System.out.print("New Password: ");
        String password = sc.nextLine();
        
       
        System.out.print("Enter your 10-digit mobile number: ");
        String mobileNumber = sc.nextLine();
        if (!isValidMobileNumber(mobileNumber)) {
            System.out.println("Invalid mobile number. Please enter a 10-digit mobile number.");
            return;
        }
        
        System.out.print("Enter Address: ");
        address = sc.nextLine();

        
        registeredUsernames.add(username);
        users.put(username, mobileNumber);
        this.name = username;
        this.password = password;
        isRegistered = true;

        System.out.println("Registration Successful. You can now login.");
    }

    private boolean isValidMobileNumber(String mobileNumber) {
        return mobileNumber.matches("\\d{10}"); 
    }

    public void loginUser() {
        if (!isRegistered) {
            System.out.println("Please register first.");
            return;
        }

        System.out.print("Enter Username: ");
        String inName = sc.nextLine();
        System.out.print("Enter Password: ");
        String inPassword = sc.nextLine();

        if (inName.equals(name) && inPassword.equals(password)) {
            System.out.println("Login Successful\nWelcome, " + inName);
            isLoggedIn = true;
        } else {
            System.out.println("Incorrect username or password.");
        }
    }

    public void selectDal() {
        System.out.println("\nSelect type of Dal:");
        System.out.println("===================================");
        System.out.println("1. Rajma Dal - Rs. 80 per kg");
        System.out.println("2. Toor Dal - Rs. 80 per kg");
        System.out.println("3. Chana Dal - Rs. 90 per kg");
        System.out.println("4. Moong Dal - Rs. 90 per kg");
        System.out.println("5. Urad Dal - Rs. 100 per kg");
        System.out.println("===================================");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        Dals selectedDal = null;
        switch (choice) {
            case 1:
                selectedDal = new Dals("Rajma Dal", 80);
                break;
            case 2:
                selectedDal = new Dals("Toor Dal", 80);
                break;
            case 3:
                selectedDal = new Dals("Chana Dal", 90);
                break;
            case 4:
                selectedDal = new Dals("Moong Dal", 90);
                break;
            case 5:
                selectedDal = new Dals("Urad Dal", 100);
                break;
            default:
                System.out.println("Invalid choice. Please select a valid dal type.");
                return;
        }

        System.out.print("Enter quantity of " + selectedDal.name + " (in kg): ");
        float quantity = sc.nextFloat();
        addToCart(selectedDal, quantity);
    }

    public void selectAtta() {
        System.out.println("\nSelect type of Atta:");
        System.out.println("===================================");
        System.out.println("1. Wheat Flour - Rs. 40 per kg");
        System.out.println("2. Besan - Rs. 60 per kg");
        System.out.println("3. Maida - Rs. 50 per kg");
        System.out.println("4. Corn Flour - Rs. 45 per kg");
        System.out.println("===================================");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        Atta selectedAtta = null;
        switch (choice) {
            case 1:
                selectedAtta = new Atta("Wheat Flour", 40);
                break;
            case 2:
                selectedAtta = new Atta("Besan", 60);
                break;
            case 3:
                selectedAtta = new Atta("Maida", 50);
                break;
            case 4:
                selectedAtta = new Atta("Corn Flour", 45);
                break;
            default:
                System.out.println("Invalid choice. Please select a valid atta type.");
                return;
        }

        System.out.print("Enter quantity of " + selectedAtta.name + " (in kg): ");
        float quantity = sc.nextFloat();
        addToCart(selectedAtta, quantity);
    }

    public void gdata() {
        System.out.println("\nChoose from the following snacks and drinks:");
        System.out.println("===================================");
        System.out.println("1. Noodle - Rs. 15");
        System.out.println("2. Cookies - Rs. 30");
        System.out.println("3. Chocolates - Rs. 20");
        System.out.println("4. Chips - Rs. 25");
        System.out.println("5. Soda - Rs. 40 per liter");
        System.out.println("6. Juice - Rs. 50 per liter");
        System.out.println("===================================");

        int choice = sc.nextInt();
        sc.nextLine(); 

        switch (choice) {
            case 1:
                System.out.print("Price of the noodle is Rs. 15.\nEnter quantity: ");
                float noodleQty = sc.nextFloat();
                addToCart(new Snacks("Noodle", 15), noodleQty);
                break;
            case 2:
                System.out.print("Price of the cookies is Rs. 30.\nEnter quantity: ");
                float cookiesQty = sc.nextFloat();
                addToCart(new Snacks("Cookies", 30), cookiesQty);
                break;
            case 3:
                System.out.print("The price of the chocolate is Rs. 20.\nEnter quantity of chocolate: ");
                float chocolateQty = sc.nextFloat();
                addToCart(new Snacks("Chocolate", 20), chocolateQty);
                break;
            case 4:
                System.out.print("Price of the chips is Rs. 25.\nEnter quantity: ");
                float chipsQty = sc.nextFloat();
                addToCart(new Snacks("Chips", 25), chipsQty);
                break;
            case 5:
                System.out.print("Price of the soda is Rs. 40.\nEnter quantity (in liters): ");
                float sodaQty = sc.nextFloat();
                addToCart(new Drinks("Soda", 40), sodaQty);
                break;
            case 6:
                System.out.print("Price of the juice is Rs. 50.\nEnter quantity (in liters): ");
                float juiceQty = sc.nextFloat();
                addToCart(new Drinks("Juice", 50), juiceQty);
                break;
            default:
                System.out.println("Invalid selection. Please enter a valid number.");
        }
    }

    public void selectSpices() {
        System.out.println("\nSelect type of Spices:");
        System.out.println("===================================");
        System.out.println("1. Turmeric - Rs. 200 per kg");
        System.out.println("2. Red Chili Powder - Rs. 250 per kg");
        System.out.println("3. Coriander Powder - Rs. 180 per kg");
        System.out.println("4. Cumin Seeds - Rs. 220 per kg");
        System.out.println("5. Garam Masala - Rs. 300 per kg");
        System.out.println("6. Salt - Rs. 30 per kg");
        System.out.println("7. Sugar - Rs. 40 per kg");
        System.out.println("===================================");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        Spices selectedSpice = null;
        switch (choice) {
            case 1:
                selectedSpice = new Spices("Turmeric", 200);
                break;
            case 2:
                selectedSpice = new Spices("Red Chili Powder", 250);
                break;
            case 3:
                selectedSpice = new Spices("Coriander Powder", 180);
                break;
            case 4:
                selectedSpice = new Spices("Cumin Seeds", 220);
                break;
            case 5:
                selectedSpice = new Spices("Garam Masala", 300);
                break;
            case 6:
                selectedSpice = new Spices("Salt", 30);
                break;
            case 7:
                selectedSpice = new Spices("Sugar", 40);
                break;
            default:
                System.out.println("Invalid choice. Please select a valid spice type.");
                return;
        }

        System.out.print("Enter quantity of " + selectedSpice.name + " (in kg): ");
        float quantity = sc.nextFloat();
        addToCart(selectedSpice, quantity);
    }

    public void addToCart(ShopItem item, float quantity) {
        cart.add(new CartItem(item, quantity)); 
        total += item.rate * quantity;
        System.out.printf("Added %s (%.2f kg) to cart. Subtotal: Rs. %.2f%n", item.name, quantity, total);
    }

    public void generateBill() {
        System.out.println("\nGenerated Bill==>\n");
        
        String dateTime = java.time.LocalDateTime.now().toString().replace("T", " ");
        
        System.out.println("===========================================================");
        System.out.printf("                    GROCERY SHOP BILL              %n");
        System.out.println("        Date and Time: " + dateTime);
        System.out.println("===========================================================");
        System.out.printf(" | %-20s| %-8s  | %-9s| %-8s  |%n", "Product Name", "Rate", "Quantity", "Price");
        System.out.println("===========================================================");
        
        for (CartItem cartItem : cart) {
            float price = cartItem.item.rate * cartItem.quantity; 
            System.out.printf(" | %-20s| Rs.%-7.2f| %-9.2f| Rs.%-7.2f|%n", cartItem.item.name, cartItem.item.rate, cartItem.quantity, price);
        }

        System.out.println("===========================================================");
        System.out.printf("Total Amount: Rs. %.2f%n", total);
        System.out.printf("Your current account balance is: Rs. %.2f%n", (accountBalance - total));
        System.out.println("Your items will be delivered in 2 to 3 days.\n");

        
        cart.clear();
        total = 0;
    }

    public void showWalletInfo() {
        System.out.printf("Your Wallet balance is Rs. %.2f%n", accountBalance);
    }

    public static void main(String[] args) {
        GroceryShop shop = new GroceryShop();
        Scanner sc = shop.sc;

        
        System.out.println("=====================================================");
        System.out.println("            WELCOME TO OUR GROCERY SHOP          ");
        System.out.println("          Where Quality Meets Convenience            ");
        System.out.println("=====================================================");
        System.out.println("               Fresh Products here!                  ");
        System.out.println("=====================================================");
        System.out.println("              Enjoy Shopping with Us!                ");
        System.out.println("=====================================================\n");

        while (!shop.isLoggedIn) {
            System.out.println("\nWrite command whatever you want to write:");
            System.out.println("\nCommands: register | login | exit");
            System.out.print("Command: ");
            String command = sc.nextLine();

            switch (command) {
                case "register":
                    shop.registerUser();
                    break;
                case "login":
                    shop.loginUser();
                    break;
                case "exit":
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }

        System.out.println("Press enter to continue...");
        sc.nextLine(); 

        while (true) {
            System.out.println("\nChoose an option from below:");
            System.out.println("1. Dals");
            System.out.println("2. Atta");
            System.out.println("3. Snacks and Drinks");
            System.out.println("4. Spices");
            System.out.println("5. Wallet Info");
            System.out.println("6. Generate Bill and Exit");
            System.out.print("Your choice: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); 
                continue;
            }

            switch (choice) {
                case 1:
                    shop.selectDal();
                    break;
                case 2:
                    shop.selectAtta();
                    break;
                case 3:
                    shop.gdata();
                    break;
                case 4:
                    shop.selectSpices();
                    break;
                case 5:
                    shop.showWalletInfo();
                    break;
                case 6:
                    shop.generateBill();
                    System.out.println("Thank you for shopping with us!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}