import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginService();

        String username, password, role = null;
        Integer customerId = null;

        while (true) {
            System.out.println("===== Welcome to Hotel Management System =====");
            System.out.println("1. Staff Sign Up");
            System.out.println("2. Login");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Create Staff Username: ");
                username = sc.nextLine();
                System.out.print("Create Password: ");
                password = sc.nextLine();
                loginService.signUpStaff(username, password);
                System.out.println("\nStaff account created successfully! Please login to continue.\n");
                // Loop back to main menu after sign-up
            } else if (choice == 2) {
                System.out.print("Username: ");
                username = sc.nextLine();
                System.out.print("Password: ");
                password = sc.nextLine();

                role = loginService.login(username, password);
                if (role == null) {
                    System.out.println("Invalid username or password. Try again.\n");
                    continue; // back to menu
                }

                customerId = loginService.getCustomerId(username);
                System.out.println("Login successful! Role: " + role);
                break; // exit loop and enter main app menu
            } else {
                System.out.println("Invalid option. Try again.\n");
            }
        }

        // Main application menu after successful login
        Customer customer = new Customer();
        Room room = new Room();
        Booking booking = new Booking();
        FoodOrder foodOrder = new FoodOrder();

        Scanner sc2 = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Hotel Management System =====");
            if (role.equals("staff")) {
                System.out.println("1. Customer Management");
                System.out.println("2. Room Management");
                System.out.println("3. Booking (Check-in / Check-out)");
                System.out.println("4. Food Ordering");
                System.out.println("5. Exit");
            } else if (role.equals("customer")) {
                System.out.println("1. View Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Order Food");
                System.out.println("4. View My Orders");
                System.out.println("5. Exit");
            }

            System.out.print("Select an option: ");
            int mainChoice = sc2.nextInt();
            sc2.nextLine();

            if (role.equals("staff")) {
                switch (mainChoice) {
                    case 1: // Customer Management
                        while (true) {
                            System.out.println("\n-- Customer Management --");
                            System.out.println("1. Add Customer");
                            System.out.println("2. View Customers");
                            System.out.println("3. Back to Main Menu");
                            System.out.print("Choice: ");
                            int custChoice = sc.nextInt();
                            sc.nextLine();

                            if (custChoice == 1) {
                                System.out.print("Name: ");
                                String name = sc.nextLine();
                                System.out.print("Phone: ");
                                String phone = sc.nextLine();
                                System.out.print("Email: ");
                                String email = sc.nextLine();
                                customer.addCustomer(name, phone, email);
                            } else if (custChoice == 2) {
                                customer.viewCustomers();
                            } else if (custChoice == 3) {
                                break; // exit customer management and return to main menu
                            } else {
                                System.out.println("Invalid choice, try again.");
                            }
                        }
                        break;

                    case 2: // Room Management
                        while (true) {
                            System.out.println("\n-- Room Management --");
                            System.out.println("1. Add Room");
                            System.out.println("2. View Rooms");
                            System.out.println("3. Back to Main Menu");
                            System.out.print("Choice: ");
                            int roomChoice = sc.nextInt();
                            sc.nextLine();

                            if (roomChoice == 1) {
                                System.out.print("Room No: ");
                                int roomNo = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Type (Single/Double): ");
                                String type = sc.nextLine();
                                System.out.print("Price per night: ");
                                double price = sc.nextDouble();
                                sc.nextLine();
                                room.addRoom(roomNo, type, price);
                            } else if (roomChoice == 2) {
                                room.viewRooms();
                            } else if (roomChoice == 3) {
                                break; // exit room management and return to main menu
                            } else {
                                System.out.println("Invalid choice, try again.");
                            }
                        }
                    break;
                    case 3: // Booking Management
                        while (true) {
                            System.out.println("\n-- Booking Management --");
                            System.out.println("1. Check-in");
                            System.out.println("2. Check-out");
                            System.out.println("3. View Bookings");
                            System.out.println("4. Back to Main Menu");
                            System.out.print("Choice: ");
                            int bookingChoice = sc.nextInt();
                            sc.nextLine();

                            if (bookingChoice == 1) {
                                System.out.print("Customer ID: ");
                                int custId = sc.nextInt();
                                System.out.print("Room No: ");
                                int roomNo = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Check-in Date (YYYY-MM-DD): ");
                                String checkIn = sc.nextLine();
                                System.out.print("Check-out Date (YYYY-MM-DD): ");
                                String checkOut = sc.nextLine();
                                booking.checkIn(custId, roomNo, checkIn, checkOut);
                            } else if (bookingChoice == 2) {
                                System.out.print("Room No: ");
                                int roomNo = sc.nextInt();
                                sc.nextLine();
                                booking.checkOut(roomNo);
                            } else if (bookingChoice == 3) {
                                booking.viewBookings();
                            } else if (bookingChoice == 4) {
                                break; // exit booking management and return to main menu
                            } else {
                                System.out.println("Invalid choice, try again.");
                            }
                        }
                        break;

                    case 4: // Food Ordering
                        while (true) {
                            System.out.println("\n-- Food Ordering --");
                            System.out.println("1. Place Order");
                            System.out.println("2. View Orders");
                            System.out.println("3. Back to Main Menu");
                            System.out.print("Choice: ");
                            int foodChoice = sc.nextInt();
                            sc.nextLine();

                            if (foodChoice == 1) {
                                System.out.print("Customer ID: ");
                                int custId = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Food Item: ");
                                String item = sc.nextLine();
                                System.out.print("Price: ");
                                double price = sc.nextDouble();
                                sc.nextLine();

                                foodOrder.placeOrder(custId, item, price);
                            } else if (foodChoice == 2) {
                                System.out.print("Customer ID: ");
                                int custId = sc.nextInt();
                                sc.nextLine();

                                foodOrder.viewOrders(custId);
                            } else if (foodChoice == 3) {
                                break;  // back to main menu
                            } else {
                                System.out.println("Invalid choice, try again.");
                            }
                        }
                        break;

                    case 5:
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } else if (role.equals("customer")) {
                switch (mainChoice) {
                    case 1:
                        room.viewRooms();
                        break;
                    case 2:
                        System.out.print("Room No: ");
                        int roomNo = sc2.nextInt();
                        sc2.nextLine();
                        System.out.print("Check-in Date (YYYY-MM-DD): ");
                        String in = sc2.nextLine();
                        System.out.print("Check-out Date (YYYY-MM-DD): ");
                        String out = sc2.nextLine();
                        booking.checkIn(customerId, roomNo, in, out);
                        break;
                    case 3:
                        System.out.print("Food Item: ");
                        String item = sc2.nextLine();
                        System.out.print("Price: ");
                        double price = sc2.nextDouble();
                        foodOrder.placeOrder(customerId, item, price);
                        break;
                    case 4:
                        foodOrder.viewOrders(customerId);
                        break;
                    case 5:
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }
    }
}
