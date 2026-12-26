import java.util.*;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;
import java.util.regex.Pattern;

// Custom Exceptions
class InvalidUPIException extends Exception {
    public InvalidUPIException(String message) {
        super(message);
    }
}

class InvalidCardException extends Exception {
    public InvalidCardException(String message) {
        super(message);
    }
}

// PaymentMethod Interface
interface PaymentMethod {
    void processPayment(Scanner sc) throws InvalidUPIException, InvalidCardException;
}

// UPI Payment Implementation
class UPIPayment implements PaymentMethod {
	public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    @Override
    public void processPayment(Scanner sc) throws InvalidUPIException {
        while (true) { // Loop until a valid UPI ID is entered
            System.out.println("Enter your UPI ID (format: example@okbizaxis, example@ybl, example@axl, or example@upi):");
            String upiId = sc.next();

            // Validate UPI ID using regex
            if (upiId.matches("[a-zA-Z0-9]+@(okbizaxis|ybl|axl|upi)")) {
                System.out.println("Payment Successful via UPI!");
                break; // Exit the loop if the UPI ID is valid
            } else {
                System.out.println(RED + "Invalid UPI ID. Please ensure it follows the format: example@okbizaxis, example@ybl, example@axl, or example@upi." + RESET);
            }
        }
    }
}

// Card Payment Implementation
class CardPayment implements PaymentMethod {
    // Define ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";

    @Override
    public void processPayment(Scanner sc) throws InvalidCardException {
        int maxAttempts = 3;
        int attempts = 0;

        // Validate Card Number
        String cardNumber = "";
        while (attempts < maxAttempts) {
            System.out.println("Enter Card Number (16 digits):");
            cardNumber = sc.next();

            if (cardNumber.matches("\\d{16}")) {
                break; // Exit the loop if the card number is valid
            } else {
                attempts++;
                System.out.println(RED + "Invalid card number. Please enter exactly 16 digits. Attempts remaining: " + (maxAttempts - attempts) + RESET);
            }
        }

        if (!cardNumber.matches("\\d{16}")) {
            throw new InvalidCardException("Maximum attempts reached. Invalid card number.");
        }

        // Validate CVV
        attempts = 0; // Reset attempts for CVV validation
        String cvv = "";
        while (attempts < maxAttempts) {
            System.out.println("Enter CVV (3 digits):");
            cvv = sc.next();

            if (cvv.matches("\\d{3}")) {
                break; // Exit the loop if the CVV is valid
            } else {
                attempts++;
                System.out.println(RED + "Invalid CVV. Please enter exactly 3 digits. Attempts remaining: " + (maxAttempts - attempts) + RESET);
            }
        }

        if (!cvv.matches("\\d{3}")) {
            throw new InvalidCardException("Maximum attempts reached. Invalid CVV.");
        }

        System.out.println(GREEN + "Payment Successful via Card!" + RESET);
    }
}// PG Class
class PG {
    private String name;
    private String location;
    private String roomType;
    private int totalAmount;
    private String facilities;

    public PG(String name, String location, String facilities) {
        this.name = name;
        this.location = location;
        this.facilities = facilities;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getFacilities() {
        return facilities;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void displayFacilities() {
        System.out.println("Facilities at " + name + ": " + facilities);
    }
}

// Customer Class
class Customer {
    private String name;
    private String phone;

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}

// User Authentication System
class UserAuthSystem {
	public static final String RESET = "\u001B[0m";
    public static final String MAGENT = "\u001B[95m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String WHITE = "\u001B[37m";
    public static final String LIGHT_BLUE = "\u001B[36m";
    private String username = "";
    private String password = "";
    private String phoneNumber = "";
    private Scanner sc = new Scanner(System.in);

    // Register a new user
    public void registerUser() {
        if (!username.isEmpty()) {
            System.out.println(LIGHT_BLUE+"A user is already registered! Only one user allowed."+RESET);
            return;
        }

        // Username Validation
        while (true) {
            System.out.print(LIGHT_BLUE+"Enter a Username: "+RESET);
            String inputUsername = sc.nextLine().trim();

            if (inputUsername.matches("[a-zA-Z]{4,18}")) {
                username = inputUsername;
                break;
            } else {
                System.out.println(RED+"Invalid username. Use alphabets only (max 18 characters)."+RESET);
            }
        }

        // Password Validation
        while (true) {
            System.out.print(YELLOW+"Enter a Password: "+RESET);
            String inputPassword = sc.nextLine().trim();

            if (isValidPassword(inputPassword)) {
                System.out.print(YELLOW+"Confirm Password: "+RESET);
                String confirmPassword = sc.nextLine().trim();

                if (inputPassword.equals(confirmPassword)) {
                    password = inputPassword;
                    break;
                } else {
                    System.out.println(RED+"Passwords do not match. Try again."+RESET);
                }
            } else {
                System.out.println(RED+"Invalid password. It must contain:"+RESET);
                System.out.println(RED+"- At least 8 characters"+RESET);
                System.out.println(RED+"- At least one uppercase letter"+RESET);
                System.out.println(RED+"- At least one special character"+RESET);
                System.out.println(RED+"- At least one numeric digit"+RESET);
            }
        }

        // Phone Number Validation & OTP Verification
while (true) {
    System.out.print(MAGENT + "Enter your Phone Number : " + RESET);
    String inputPhone = sc.nextLine().trim();

    // Validate phone number format
    if (inputPhone.matches("[6789]\\d{9}")) {
        String otp = generateOTP();
        System.out.println("OTP sent to your phone: " + otp);

        System.out.print(RED + "Enter the OTP to verify: " + RESET);
        String enteredOtp = sc.nextLine().trim();

        // Verify OTP
        if (enteredOtp.equals(otp)) {
            phoneNumber = inputPhone;
            System.out.println(GREEN + "Phone number verified successfully!" + RESET);
            break;
        } else {
            System.out.println(RED + "Invalid OTP. Please try again." + RESET);
        }
    } else {
        System.out.println(RED + "Invalid phone number. Must be 10 digits and start with 6, 7, 8, or 9." + RESET);
    }
}

        System.out.println(GREEN+"Registration successful! You can now log in."+RESET);
    }

    // Login User
    public void loginUser() {
        if (username.isEmpty()) {
            System.out.println(RED+"No registered user found. Please register first."+RESET);
            return;
        }

        System.out.print(GREEN+"Enter Username: "+RESET);
        String inputUsername = sc.nextLine().trim();

        System.out.print(GREEN+"Enter Password: "+RESET);
        String inputPassword = sc.nextLine().trim();

        if (inputUsername.equals(username) && inputPassword.equals(password)) {
            System.out.println(GREEN+"Login successful! Welcome back, " + username + "!"+RESET);
            PGBookingSystem.displayLocations();
        } else {
            System.out.println(RED+"Invalid username or password. Try again."+RESET);
        }
    }

    // Reset Password
    public void resetPassword() {
        if (username.isEmpty()) {
            System.out.println(RED+"No registered user found. Please register first."+RESET);
            return;
        }

        System.out.print(YELLOW+"Enter your Username: "+RESET);
        String inputUsername = sc.nextLine().trim();

        if (!inputUsername.equals(username)) {
            System.out.println(YELLOW+"Username not found. Please try again."+RESET);
            return;
        }

        String otp = generateOTP();
        System.out.println("OTP sent to your registered phone: " + otp);

        System.out.print(GREEN+"Enter the OTP to proceed: "+RESET);
        String enteredOtp = sc.nextLine().trim();

        if (enteredOtp.equals(otp)) {
            while (true) {
                System.out.print(YELLOW+"Enter a New Password: "+RESET);
                String newPassword = sc.nextLine().trim();

                if (isValidPassword(newPassword) && !newPassword.equals(password)) {
                    System.out.print(MAGENT+"Confirm New Password: "+RESET);
                    String confirmPassword = sc.nextLine().trim();

                    if (newPassword.equals(confirmPassword)) {
                        password = newPassword;
                        System.out.println(YELLOW+"Password reset successful!"+RESET);
                        break;
                    } else {
                        System.out.println(MAGENT+"Passwords do not match. Try again."+RESET);
                    }
                } else {
                    System.out.println("Invalid password or same as old password. Must contain:"+RESET);
                    System.out.println(BLUE+"- At least 8 characters"+RESET);
                    System.out.println(BLUE+"- At least one uppercase letter"+RESET);
                    System.out.println(BLUE+"- At least one special character"+RESET);
                    System.out.println(BLUE+"- At least one numeric digit"+RESET);
                }
            }
        } else {
            System.out.println(RED+"Invalid OTP. Please try again."+RESET);
        }
    }

    // Password validation
    private boolean isValidPassword(String password) {
        return password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*(),.?\":{}|<>]).{8,}$");
    }

    // OTP generation
    private String generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    // Main Menu
    public void showMenu() {
        while (true) {
            System.out.println(	MAGENT+"\nHotel Booking System - User Authentication"+RESET);
            System.out.println(BLUE+"1. Register New User"+RESET);
            System.out.println(GREEN+"2. Login"+RESET);
            System.out.println(YELLOW+"3. Forgot Password"+RESET);
            System.out.println(MAGENT+"4. Exit"+RESET);
            System.out.print(BLUE+"Enter your choice: "+RESET);

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println(RED+"Invalid input. Enter a number between 1-4."+RESET);
                continue;
            }

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginUser();
                    break;
                case 3:
                    resetPassword();
                    break;
                case 4:
                    System.out.println(GREEN+"Thank you! Exiting system..."+RESET);
                    sc.close();
                    return;
                default:
                    System.out.println(RED+"Invalid choice. Please try again."+RESET);
            }
        }
    }
}

// Main Booking System
class PGBookingSystem {
    static Scanner sc = new Scanner(System.in);
    static PG selectedPG;
    static Customer customer;
    static PaymentMethod paymentMethod;
    static String pgName;
    static String roomType;
    static int totalAmount;
    static String facilities;
	// ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String MAGENT = "\u001B[95m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String WHITE = "\u001B[37m";
    public static final String LIGHT_BLUE = "\u001B[36m";


    public static void main(String[] args) {
	System.out.println(MAGENT+"                 					=======WELCOME TO PG BOOKING SYSTEM=======       "+RESET);
	System.out.println();	
	System.out.println(GREEN+"				H     H "+" Y     Y "+" D D D D  "+" E E E E "+" R R R  "+"    A    "+" B B B  "+"     A     "+"  D D D D    "+RESET );
	System.out.println(GREEN+"				H     H "+"  Y   Y  "+" D      D "+" E       "+" R    R "+"   A A   "+" B    B "+"    A A    "+"  D      D   "+RESET );
	System.out.println(GREEN+"				H H H H "+"    Y    "+" D      D "+" E E E   "+" R R R  "+"  A   A  "+" B B B  "+"   A   A   "+"  D      D   "+RESET );
	System.out.println(GREEN+"				H     H "+"    Y    "+" D      D "+" E       "+" R  R   "+" A A A A "+" B    B "+"  A A A A  "+"  D      D   "+RESET );
	System.out.println(GREEN+"				H     H "+"    Y    "+" D D D D  "+" E E E E "+" R   R  "+"A       A"+" B B B  "+" A       A "+"  D D D D    "+RESET );

        try {
            UserAuthSystem authSystem = new UserAuthSystem();
            authSystem.showMenu();
        } catch (Exception e) {
            System.out.println(RED+"An unexpected error occurred: " + e.getMessage()+RESET);
        } finally {
            sc.close();
            System.out.println(LIGHT_BLUE+"Thank you for using PG Booking System."+RESET);
        }
    }

    // Display Locations
    static void displayLocations() {
        try {
		System.out.println();
            System.out.println(WHITE+"Welcome to PG Booking System!"+RESET);
            System.out.println(GREEN+"Select your location:"+RESET);
            System.out.println(RED+"1. Madhapur"+RESET);
            System.out.println(MAGENT+"2. KPHB"+RESET);
            System.out.println(YELLOW+"3. Kukatpally"+RESET);
            System.out.println(BLUE+"4. Ameerpet"+RESET);
            System.out.println(GREEN+"5. Balanagar"+RESET);
            System.out.println(WHITE+"6. Exit"+RESET);
            System.out.print(BLUE+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
		System.out.println();
            switch (n) {
                case 1:
                    displayMadhapur();
                    break;
                case 2:
                    displayKPHBColony();
                    break;
                case 3:
                    displayKukatpally();
                    break;
                case 4:
                    displayAmeerpet();
                    break;
                case 5:
                    displayBalanagar();
                    break;
                case 6:
                    System.exit(0);
                    break;
                default:
                    System.out.println(YELLOW+"Invalid option, please try again."+RESET);
                    displayLocations();
            }
        } catch (InputMismatchException e) {
            System.out.println(BLUE+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayLocations();
        } catch (Exception e) {
            System.out.println(LIGHT_BLUE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Madhapur Location
    static void displayMadhapur() {
        try {
            System.out.println(LIGHT_BLUE+"Madhapur PG Options:"+RESET);
            System.out.println(WHITE+"1. Men's PG"+RESET);
            System.out.println(BLUE+"2. Women's PG"+RESET);
            System.out.println(YELLOW+"3. Co-Living PG"+RESET);
            System.out.println(GREEN+"4. Back to Main Menu"+RESET);
            System.out.print(RED+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
		System.out.println();

            switch (n) {
                case 1:
                    displayMadhapurMenPg();
                    break;
                case 2:
                    displayMadhapurWomenPg();
                    break;
                case 3:
                    displayMadhapurCoLivingPg();
                    break;
                case 4:
                    displayLocations();
                    break;
                default:
                    System.out.println(MAGENT+"Invalid option, please try again."+RESET);
                    displayMadhapur();
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            displayMadhapur();
        } catch (Exception e) {
            System.out.println(BLUE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Madhapur Men’s PG
    static void displayMadhapurMenPg() {
        System.out.println(GREEN+"Types of Men's PG in Madhapur"+RESET);
        System.out.println(WHITE+"1. Vinay PG"+RESET);
        System.out.println(LIGHT_BLUE+"2. Raj PG"+RESET);
        System.out.println(YELLOW+"3. Karan PG"+RESET);
        System.out.println(RED+"4. Pavan PG"+RESET);
        System.out.println(MAGENT+"5. Rakesh PG"+RESET);
        System.out.println("6. Back To Details");
        System.out.print(BLUE+"Enter your Choice: "+RESET);
        int n = sc.nextInt();
System.out.println();

        switch (n) {
            case 1:
                displayRoomOptions(WHITE+"Vinay PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                break;
            case 2:
                displayRoomOptions(LIGHT_BLUE+"Raj PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                break;
            case 3:
                displayRoomOptions(RED+"Karan PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                break;
            case 4:
                displayRoomOptions(GREEN+"Pavan PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                break;
            case 5:
                displayRoomOptions(YELLOW+"Rakesh PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                break;
            case 6:
                displayMadhapur();
                break;
            default:
                System.out.println("Invalid option, please try again.");
                displayMadhapurMenPg();
        }
    }

    // Madhapur Women's PG
    static void displayMadhapurWomenPg() {
        try {
            System.out.println(RED+"Types of Women's PG in Madhapur"+RESET);
            System.out.println(YELLOW+"1. Swetha PG"+RESET);
            System.out.println(GREEN+"2. Pooja PG"+RESET);
            System.out.println(MAGENT+"3. Hima PG"+RESET);
            System.out.println(BLUE+"4. Divya PG"+RESET);
            System.out.println(WHITE+"5. Back To Details"+RESET);
            System.out.print(LIGHT_BLUE+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(WHITE+"Swetha PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis)"+RESET);
                    break;
                case 2:
                    displayRoomOptions(BLUE+"Pooja PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis)"+RESET);
                    break;
                case 3:
                    displayRoomOptions(YELLOW+"Hima PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis)"+RESET);
                    break;
                case 4:
                    displayRoomOptions(LIGHT_BLUE+"Divya PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis)"+RESET);
                    break;
                case 5:
                    displayMadhapur();
                    break;
                default:
                    System.out.println(RED+"Invalid option, please try again."+RESET);
                    displayMadhapurWomenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(GREEN+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayMadhapurWomenPg();
        } catch (Exception e) {
            System.out.println(MAGENT+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Madhapur Co-Living PG
    static void displayMadhapurCoLivingPg() {
        try {
            System.out.println(LIGHT_BLUE+"Types of Co-Living PG in Madhapur"+RESET);
            System.out.println(BLUE+"1. Sky Co-Living PG"+RESET);
            System.out.println(WHITE+"2. Live Well Co-Living PG"+RESET);
            System.out.println(GREEN+"3. Aadya Co-Living PG"+RESET);
            System.out.println(YELLOW+"4. Back To Details"+RESET);
            System.out.print(RED+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(BLUE+"Sky Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess"+RESET);
                    break;
                case 2:
                    displayRoomOptions(YELLOW+"Live Well Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess"+RESET);
                    break;
                case 3:
                    displayRoomOptions(MAGENT+"Aadya Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess"+RESET);
                    break;
                case 4:
                    displayMadhapur();
                    break;
                default:
                    System.out.println(WHITE+"Invalid option, please try again."+RESET);
                    displayMadhapurCoLivingPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(GREEN+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayMadhapurCoLivingPg();
        } catch (Exception e) {
            System.out.println(RED+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // KPHB Location
    static void displayKPHBColony() {
        try {
            System.out.println(WHITE+"KPHB Colony PG Options:"+RESET);
            System.out.println(RED+"1. Men's PG"+RESET);
            System.out.println(BLUE+"2. Women's PG"+RESET);
            System.out.println(LIGHT_BLUE+"3. Co-Living PG"+RESET);
            System.out.println(GREEN+"4. Back to Main Menu"+RESET);
            System.out.print(YELLOW+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayKPHBColonyMenPg();
                    break;
                case 2:
                    displayKPHBColonyWomenPg();
                    break;
                case 3:
                    displayKPHBColonyCoLivingPg();
                    break;
                case 4:
                    displayLocations();
                    break;
                default:
                    System.out.println(MAGENT+"Invalid option, please try again."+RESET);
                    displayKPHBColony();
            }
        } catch (InputMismatchException e) {
            System.out.println(BLUE+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayKPHBColony();
        } catch (Exception e) {
            System.out.println(WHITE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // KPHB Men’s PG
    static void displayKPHBColonyMenPg() {
        try {
            System.out.println(RED+"Types of Men's PG in KPHB Colony"+RESET);
            System.out.println(YELLOW+"1. Swamy PG"+RESET);
            System.out.println(GREEN+"2. Manikanta PG"+RESET);
            System.out.println(BLUE+"3. Vipin PG"+RESET);
            System.out.println(WHITE+"4. Sudharshan PG"+RESET);
            System.out.println(MAGENT+"5. Back To Details"+RESET);
            System.out.print(LIGHT_BLUE+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayNoRoomsAvaliable(BLUE+"Swamy PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 2:
                    displayNoRoomsAvaliable(GREEN+"Manikanta PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 3:
                    displayNoRoomsAvaliable(LIGHT_BLUE+"Vipin PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 4:
                    displayNoRoomsAvaliable(YELLOW+"Sudharshan PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 5:
                    displayKPHBColony();
                    break;
                default:
                    System.out.println(RED+"Invalid option, please try again."+RESET);
                    displayKPHBColonyMenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(MAGENT+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayKPHBColonyMenPg();
        } catch (Exception e) {
            System.out.println(WHITE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // KPHB Women's PG
    static void displayKPHBColonyWomenPg() {
        try {
            System.out.println(LIGHT_BLUE+"Types of Women's PG in KPHB Colony"+RESET);
            System.out.println(WHITE+"1. Srinidhi PG"+RESET);
            System.out.println(GREEN+"2. Sri Divya PG"+RESET);
            System.out.println(BLUE+"3. Sri Devi PG"+RESET);
            System.out.println(YELLOW+"4. Sri Kanthi PG"+RESET);
            System.out.println(MAGENT+"5. Back To Details"+RESET);
            System.out.print(RED+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(YELLOW+"Srinidhi PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 2:
                    displayRoomOptions(GREEN+"Sri Divya PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 3:
                    displayRoomOptions(WHITE+"Sri Devi PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 4:
                    displayRoomOptions(RED+"Sri Kanthi PG", "Gym, Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 5:
                    displayKPHBColony();
                    break;
                default:
                    System.out.println(BLUE+"Invalid option, please try again."+RESET);
                    displayKPHBColonyWomenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(MAGENT+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayKPHBColonyWomenPg();
        } catch (Exception e) {
            System.out.println(LIGHT_BLUE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // KPHB Co-Living PG
    static void displayKPHBColonyCoLivingPg() {
        try {
            System.out.println(BLUE+"Types of Co-Living PG in KPHB Colony"+RESET);
            System.out.println(RED+"1. Aadhi Co-Living PG"+RESET);
            System.out.println(WHITE+"2. Harsha Co-Living PG"+RESET);
            System.out.println(YELLOW+"3. CV Co-Living PG"+RESET);
            System.out.println(LIGHT_BLUE+"4. Back To Details"+RESET);
            System.out.print(MAGENT+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(RED+"Aadhi Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Badminton Court"+RESET);
                    break;
                case 2:
                    displayRoomOptions(LIGHT_BLUE+"Harsha Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Badminton Court"+RESET);
                    break;
                case 3:
                    displayRoomOptions(BLUE+"CV Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess"+RESET);
                    break;
                case 4:
                    displayKPHBColony();
                    break;
                default:
                    System.out.println(YELLOW+"Invalid option, please try again."+RESET);
                    displayKPHBColonyCoLivingPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(MAGENT+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayKPHBColonyCoLivingPg();
        } catch (Exception e) {
            System.out.println(WHITE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Kukatpally Location
    static void displayKukatpally() {
        try {
            System.out.println(YELLOW+"Kukatpally PG Options:"+RESET);
            System.out.println(GREEN+"1. Men's PG"+RESET);
            System.out.println(RED+"2. Women's PG"+RESET);
            System.out.println(BLUE+"3. Co-Living PG"+RESET);
            System.out.println(MAGENT+"4. Back to Main Menu"+RESET);
            System.out.print(WHITE+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayKukatpallyMenPg();
                    break;
                case 2:
                    displayKukatpallyWomenPg();
                    break;
                case 3:
                    displayKukatpallyCoLivingPg();
                    break;
                case 4:
                    displayLocations();
                    break;
                default:
                    System.out.println(LIGHT_BLUE+"Invalid option, please try again."+RESET);
                    displayKukatpally();
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            displayKukatpally();
        } catch (Exception e) {
            System.out.println(RED+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Kukatpally Men’s PG
    static void displayKukatpallyMenPg() {
        try {
            System.out.println(GREEN+"Types of Men's PG in Kukatpally"+RESET);
            System.out.println(BLUE+"1. Mani PG"+RESET);
            System.out.println(MAGENT+"2. Dhanu PG"+RESET);
            System.out.println(YELLOW+"3. Mohan PG"+RESET);
            System.out.println(WHITE+"4. Sukdev PG"+RESET);
            System.out.println(LIGHT_BLUE+"5. Back To Details"+RESET);
            System.out.print("Enter your Choice: ");
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(BLUE+"Mani PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 2:
                    displayRoomOptions(GREEN+"Dhanu PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 3:
                    displayRoomOptions(YELLOW+"Mohan PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 4:
                    displayRoomOptions("Sukdev PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply");
                    break;
                case 5:
                    displayKukatpally();
                    break;
                default:
                    System.out.println(LIGHT_BLUE+"Invalid option, please try again."+RESET);
                    displayKukatpallyMenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(MAGENT+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayKukatpallyMenPg();
        } catch (Exception e) {
            System.out.println(GREEN+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Kukatpally Women's PG
    static void displayKukatpallyWomenPg() {
        try {
            System.out.println(YELLOW+"Types of Women's PG in Kukatpally"+RESET);
            System.out.println(BLUE+"1. Godavari PG"+RESET);
            System.out.println(RED+"2. Kaveri PG"+RESET);
            System.out.println(LIGHT_BLUE+"3. Narmada PG"+RESET);
            System.out.println(GREEN+"4. Ganga PG"+RESET);
            System.out.println(MAGENT+"5. Back To Details"+RESET);
            System.out.print("Enter your Choice: ");
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(YELLOW+"Godavari PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 2:
                    displayRoomOptions(BLUE+"Kaveri PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 3:
                    displayRoomOptions(GREEN+"Narmada PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 4:
                    displayRoomOptions(LIGHT_BLUE+"Ganga PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Badminton Court)"+RESET);
                    break;
                case 5:
                    displayKukatpally();
                    break;
                default:
                    System.out.println(MAGENT+"Invalid option, please try again."+RESET);
                    displayKukatpallyWomenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(RED+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayKukatpallyWomenPg();
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    // Kukatpally Co-Living PG
    static void displayKukatpallyCoLivingPg() {
        try {
            System.out.println(MAGENT+"Types of Co-Living PG in Kukatpally"+RESET);
            System.out.println(GREEN+"1. Rose Co-Living PG"+RESET);
            System.out.println(YELLOW+"2. Inn Co-Living PG"+RESET);
            System.out.println(RED+"3. Gamya Co-Living PG"+RESET);
            System.out.println(BLUE+"4. Back To Details"+RESET);
            System.out.print(LIGHT_BLUE+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(GREEN+"Rose Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess, Badminton Court"+RESET);
                    break;
                case 2:
                    displayRoomOptions(YELLOW+"Inn Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess, Badminton Court"+RESET);
                    break;
                case 3:
                    displayRoomOptions(MAGENT+"Gamya Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess, Badminton Court"+RESET);
                    break;
                case 4:
                    displayKukatpally();
                    break;
                default:
                    System.out.println(RED+"Invalid option, please try again."+RESET);
                    displayKukatpallyCoLivingPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(BLUE+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayKukatpallyCoLivingPg();
        } catch (Exception e) {
            System.out.println(LIGHT_BLUE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Ameerpet Location
    static void displayAmeerpet() {
        try {
            System.out.println(LIGHT_BLUE+"Ameerpet PG Options:"+RESET);
            System.out.println(MAGENT+"1. Men's PG"+RESET);
            System.out.println(RED+"2. Women's PG"+RESET);
            System.out.println(YELLOW+"3. Co-Living PG"+RESET);
            System.out.println(BLUE+"4. Back to Main Menu"+RESET);
            System.out.print(GREEN+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
		System.out.println();

            switch (n) {
                case 1:
                    displayAmeerpetMenPg();
                    break;
                case 2:
                    displayAmeerpetWomenPg();
                    break;
                case 3:
                    displayAmeerpetCoLivingPg();
                    break;
                case 4:
                    displayLocations();
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
                    displayAmeerpet();
            }
        } catch (InputMismatchException e) {
            System.out.println(MAGENT+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayAmeerpet();
        } catch (Exception e) {
            System.out.println(YELLOW+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Ameerpet Men’s PG
    static void displayAmeerpetMenPg() {
        try {
            System.out.println(WHITE+"Types of Men's PG in Ameerpet"+RESET);
            System.out.println(RED+"1. Surya PG"+RESET);
            System.out.println(GREEN+"2. Deva PG"+RESET);
            System.out.println(BLUE+"3. Varadha PG"+RESET);
            System.out.println(YELLOW+"4. Vishnu PG"+RESET);
            System.out.println(MAGENT+"5. Pandit PG"+RESET);
            System.out.println(LIGHT_BLUE+"6. Back To Details"+RESET);
            System.out.print("Enter your Choice: ");
            int n = sc.nextInt();
		System.out.println();

            switch (n) {
                case 1:
                    displayNoRoomsAvaliable(BLUE+"Surya PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 2:
                    displayNoRoomsAvaliable(YELLOW+"Deva PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 3:
                    displayNoRoomsAvaliable(RED+"Varadha PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 4:
                    displayNoRoomsAvaliable(WHITE+"Vishnu PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 5:
                    displayNoRoomsAvaliable(GREEN+"Pandit PG", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 6:
                    displayAmeerpet();
                    break;
                default:
                    System.out.println(LIGHT_BLUE+"Invalid option, please try again."+RESET);
                    displayAmeerpetMenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            displayAmeerpetMenPg();
        } catch (Exception e) {
            System.out.println(MAGENT+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Ameerpet Women's PG
    static void displayAmeerpetWomenPg() {
        try {
            System.out.println(YELLOW+"Types of Women's PG in Ameerpet"+RESET);
            System.out.println(LIGHT_BLUE+"1. Devasena PG"+RESET);
            System.out.println(MAGENT+"2. Arundati PG"+RESET);
            System.out.println(BLUE+"3. Kanchana PG"+RESET);
            System.out.println(GREEN+"4. Lakshmi PG"+RESET);
            System.out.println(RED+"5. Back To Details"+RESET);
            System.out.print(WHITE+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
		System.out.println();

            switch (n) {
                case 1:
                    displayNoRoomsAvaliable(LIGHT_BLUE+"Devasena PG", "Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 2:
                    displayNoRoomsAvaliable(YELLOW+"Arundati PG", "Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 3:
                    displayNoRoomsAvaliable(GREEN+"Kanchana PG", "Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 4:
                    displayNoRoomsAvaliable(WHITE+"Lakshmi PG", "Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 5:
                    displayAmeerpet();
                    break;
                default:
                    System.out.println(BLUE+"Invalid option, please try again."+RESET);
                    displayAmeerpetWomenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(MAGENT+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayAmeerpetWomenPg();
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    // Ameerpet Co-Living PG
    static void displayAmeerpetCoLivingPg() {
        try {
            System.out.println(RED+"Types of Co-Living PG in Ameerpet"+RESET);
            System.out.println(BLUE+"1. Aura Co-Living PG"+RESET);
            System.out.println(GREEN+"2. Nest Co-Living PG"+RESET);
            System.out.println(YELLOW+"3. Mansion Co-Living PG"+RESET);
            System.out.println(WHITE+"4. Back To Details"+RESET);
            System.out.print(MAGENT+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(LIGHT_BLUE+"Aura Co-Living", "Laundry, Wifi, Hotwater Supply, Chess, Badminton Court"+RESET);
                    break;
                case 2:
                    displayRoomOptions(RED+"Nest Co-Living", "Laundry, Wifi, Hotwater Supply, Chess, Badminton Court"+RESET);
                    break;
                case 3:
                    displayRoomOptions(YELLOW+"Mansion Co-Living", "Laundry, Wifi, Hotwater Supply, Chess, Badminton Court"+RESET);
                    break;
                case 4:
                    displayAmeerpet();
                    break;
                default:
                    System.out.println(GREEN+"Invalid option, please try again."+RESET);
                    displayAmeerpetCoLivingPg();
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            displayAmeerpetCoLivingPg();
        } catch (Exception e) {
            System.out.println(BLUE+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Balanagar Location
    static void displayBalanagar() {
        try {
            System.out.println(LIGHT_BLUE+"Balanagar PG Options:"+RESET);
            System.out.println(RED+"1. Men's PG"+RESET);
            System.out.println(GREEN+"2. Women's PG"+RESET);
            System.out.println(BLUE+"3. Co-Living PG"+RESET);
            System.out.println(YELLOW+"4. Back to Main Menu"+RESET);
            System.out.print("Enter your Choice: ");
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayBalanagarMenPg();
                    break;
                case 2:
                    displayBalanagarWomenPg();
                    break;
                case 3:
                    displayBalanagarCoLivingPg();
                    break;
                case 4:
                    displayLocations();
                    break;
                default:
                    System.out.println(MAGENT+"Invalid option, please try again."+RESET);
                    displayBalanagar();
            }
        } catch (InputMismatchException e) {
            System.out.println(RED+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayBalanagar();
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    // Balanagar Men’s PG
    static void displayBalanagarMenPg() {
        try {
            System.out.println(MAGENT+"Types of Men's PG in Balanagar");
            System.out.println(BLUE+"1. Rajesh PG"+RESET);
            System.out.println(WHITE+"2. Sunil PG"+RESET);
            System.out.println(YELLOW+"3. Vinod PG"+RESET);
            System.out.println(GREEN+"4. Manohar PG"+RESET);
            System.out.println(LIGHT_BLUE+"5. Back To Details"+RESET);
            System.out.print("Enter your Choice: ");
            int n = sc.nextInt();
		System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(YELLOW+"Rajesh PG", "Gym, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 2:
                    displayRoomOptions(BLUE+"Sunil PG", "Gym, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 3:
                    displayRoomOptions(MAGENT+"Vinod PG", "Gym, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 4:
                    displayRoomOptions(GREEN+"Manohar PG", "Gym, Laundry, Wifi, Hotwater Supply"+RESET);
                    break;
                case 5:
                    displayBalanagar();
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
                    displayBalanagarMenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(RED+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayBalanagarMenPg();
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    // Balanagar Women's PG
    static void displayBalanagarWomenPg() {
        try {
            System.out.println(LIGHT_BLUE+"Types of Women's PG in Balanagar"+RESET);
            System.out.println(GREEN+"1. Sushma PG"+RESET);
            System.out.println(RED+"2. Mounika PG"+RESET);
            System.out.println(BLUE+"3. Aruna PG"+RESET);
            System.out.println(YELLOW+"4. Prathima PG"+RESET);
            System.out.println(MAGENT+"5. Back To Details"+RESET);
            System.out.print("Enter your Choice: ");
            int n = sc.nextInt();
		System.out.println();

            switch (n) {
                case 1:
                    displayNoRoomsAvaliable(GREEN+"Sushma PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis, Badminton Court)"+RESET);
                    break;
                case 2:
                    displayNoRoomsAvaliable(RED+"Mounika PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis)"+RESET);
                    break;
                case 3:
                    displayNoRoomsAvaliable(LIGHT_BLUE+"Aruna PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis, Badminton Court)"+RESET);
                    break;
                case 4:
                    displayNoRoomsAvaliable(MAGENT+"Prathima PG", "Laundry, Wifi, Hotwater Supply, Games (Carroms, Table Tennis, Badminton Court)"+RESET);
                    break;
                case 5:
                    displayBalanagar();
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
                    displayBalanagarWomenPg();
            }
        } catch (InputMismatchException e) {
            System.out.println(YELLOW+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayBalanagarWomenPg();
        } catch (Exception e) {
            System.out.println(MAGENT+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Balanagar Co-Living PG
    static void displayBalanagarCoLivingPg() {
        try {
            System.out.println(RED+"Types of Co-Living PG in Balanagar"+RESET);
            System.out.println(BLUE+"1. Hamsa Co-Living PG"+RESET);
            System.out.println(YELLOW+"2. Pooja Co-Living PG"+RESET);
            System.out.println(GREEN+"3. Shakthi Co-Living PG"+RESET);
            System.out.println("4. Back To Details");
            System.out.print(MAGENT+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    displayRoomOptions(LIGHT_BLUE+"Hamsa Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess"+RESET);
                    break;
                case 2:
                    displayRoomOptions(GREEN+"Pooja Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess"+RESET);
                    break;
                case 3:
                    displayRoomOptions(RED+"Shakthi Co-Living", "Gym, Parking Available, Laundry, Wifi, Hotwater Supply, Chess"+RESET);
                    break;
                case 4:
                    displayBalanagar();
                    break;
                default:
                    System.out.println(BLUE+"Invalid option, please try again."+RESET);
                    displayBalanagarCoLivingPg();
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            displayBalanagarCoLivingPg();
        } catch (Exception e) {
            System.out.println(MAGENT+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Room Options
    static void displayRoomOptions(String pgName, String facilities) {
        try {
            PGBookingSystem.pgName = pgName; // Store PG name
            PGBookingSystem.facilities = facilities; // Store facilities
            System.out.println(LIGHT_BLUE+"PG Name: " + pgName+RESET);
            System.out.println(YELLOW+"1. Single Room - Price: Rs.7,000"+RESET);
            System.out.println("2. Sharing Room (2) - Price: Rs.4,000");
            System.out.println(MAGENT+"3. Sharing Room (3) - Price: Rs.3,500"+RESET);
            System.out.println(GREEN+"4. Back to PG List"+RESET);
            System.out.print(RED+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
	System.out.println();

            switch (n) {
                case 1:
                    roomType = "Single Room";
                    totalAmount = 7000;
                    displayFacilitiesAndMenu(pgName, facilities);
                    break;
                case 2:
                    roomType = "Sharing Room (2)";
                    totalAmount = 4000;
                    displayFacilitiesAndMenu(pgName, facilities);
                    break;
                case 3:
                    roomType = "Sharing Room (3)";
                    totalAmount = 3500;
                    displayFacilitiesAndMenu(pgName, facilities);
                    break;
                case 4:
                    displayLocations();
                    break;
                default:
                    System.out.println(LIGHT_BLUE+"Invalid option, please try again."+RESET);
                    displayRoomOptions(pgName, facilities);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            displayRoomOptions(pgName, facilities);
        } catch (Exception e) {
            System.out.println(MAGENT+"An error occurred: " + e.getMessage()+RESET);
        }
    }

// NoRoomsAvaliable Options
    static void displayNoRoomsAvaliable(String pgName, String facilities) {
        try {
            PGBookingSystem.pgName = pgName; // Store PG name
            PGBookingSystem.facilities = facilities; // Store facilities
            System.out.println(GREEN+"PG Name: " + pgName+RESET);
            System.out.println(YELLOW+"1. Single Room - Price: Rs.7,000"+RESET);
            System.out.println(BLUE+"2. Sharing Room (2) - Price: Rs.4,000"+RESET);
            System.out.println("3. Sharing Room (3) - Price: Rs.3,500");
            System.out.println(MAGENT+"4. Back to PG List"+RESET);
            System.out.print(LIGHT_BLUE+"Enter your Choice: "+RESET);
            int n = sc.nextInt();
		System.out.println();

            switch (n) {
                case 1:
                    System.out.println(RED+"No Rooms Avaliable"+RESET);
                   
                    break;
                case 2:
                    System.out.println(YELLOW+"No Rooms Avaliable"+RESET);
                    
                    break;
                case 3:
                    System.out.println(GREEN+"No Rooms Avaliable"+RESET);
                    
                    break;
                case 4:
                    displayLocations();
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
                    displayNoRoomsAvaliable(pgName, facilities);
            }
        } catch (InputMismatchException e) {
            System.out.println(MAGENT+"Invalid input! Please enter a number."+RESET);
            sc.next(); // Clear invalid input
            displayNoRoomsAvaliable(pgName, facilities);
        } catch (Exception e) {
            System.out.println(LIGHT_BLUE+"An error occurred: " + e.getMessage()+RESET);
        }
    }



    // Display Facilities and Menu
    static void displayFacilitiesAndMenu(String pgName, String facilities) {
        try {
            System.out.println(BLUE+"Select an option:"+RESET);
            System.out.println(MAGENT+"1. View Facilities"+RESET);
            System.out.println(YELLOW+"2. View Daily Food Menu"+RESET);
            System.out.println(GREEN+"3. Book Now"+RESET);
	System.out.print(LIGHT_BLUE+"Enter your Choice: "+RESET);
            int option = sc.nextInt();
		System.out.println();

            switch (option) {
                case 1:
                    System.out.println(LIGHT_BLUE+"Facilities at " + pgName + ": " + facilities+RESET);
                    displayFacilitiesAndMenu(pgName, facilities); // Show options again
                    break;
                case 2:
                    displayDailyFoodMenu();
                    displayFacilitiesAndMenu(pgName, facilities); // Show options again
                    break;
                case 3:
                    processPayment();
                    break;
                default:
                    System.out.println(RED+"Invalid option, please try again."+RESET);
                    displayFacilitiesAndMenu(pgName, facilities);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            displayFacilitiesAndMenu(pgName, facilities);
        } catch (Exception e) {
            System.out.println(MAGENT+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Display Daily Food Menu
    static void displayDailyFoodMenu() {
        System.out.println(RED+"Daily Food Menu:"+RESET);
        System.out.println(BLUE+"Sunday: Idli, Vada, Chutney | Rice, Sambar, Curry, Curd | Chapati, Dal, Paneer Butter Masala"+RESET);
        System.out.println(GREEN+"Monday: Poha, Tea | Rice, Rasam, Fry, Curd | Chapati, Dal, Aloo Gobi"+RESET);
        System.out.println(YELLOW+"Tuesday: Upma, Coconut Chutney | Rice, Sambar, Curry, Curd | Chapati, Dal, Bhindi Masala"+RESET);
        System.out.println(MAGENT+"Wednesday: Dosa, Chutney, Sambar | Rice, Rasam, Fry, Curd | Chapati, Dal, Mix Veg"+RESET);
        System.out.println("Thursday: Idli, Vada, Chutney | Rice, Sambar, Curry, Curd | Chapati, Dal, Jeera Aloo");
        System.out.println(LIGHT_BLUE+"Friday: Pongal, Coconut Chutney | Rice, Rasam, Fry, Curd | Chapati, Dal, Chole Masala"+RESET);
        System.out.println("Saturday: Uttapam, Chutney | Rice, Sambar, Curry, Curd | Chapati, Dal, Palak Paneer");
    }

    // Process Payment
    static void processPayment() {
        try {
            // --- CUSTOMER DETAILS ---
            System.out.println();
            System.out.println(BLUE+"-----------CUSTOMER DETAILS----------"+RESET);

            System.out.print(LIGHT_BLUE + "Enter your Name: " + RESET);
sc.nextLine(); // Clear buffer
String name = sc.nextLine();

// Validate name
while (true) {
    if (name.trim().isEmpty()) {
        System.out.println(RED + "Name cannot be empty. Please enter your name." + RESET);
    } else if (!name.matches("[a-zA-Z\\s]{2,50}")) {
        System.out.println(RED + "Invalid name. Name should contain only alphabets and spaces, and be between 2 to 50 characters." + RESET);
    } else {
        break; // Exit the loop if the name is valid
    }
    System.out.print(LIGHT_BLUE + "Enter your Name: " + RESET);
    name = sc.nextLine();
}
		

            System.out.print(GREEN + "Enter your Phone Number: " + RESET);
String phone = sc.next();

// Validate phone number
while (true) {
    if (phone.trim().isEmpty()) {
        System.out.println(RED + "Phone number cannot be empty. Please enter your phone number." + RESET);
    } else if (!phone.matches("[6789]\\d{9}")) {
        System.out.println(RED + "Invalid phone number. Phone number must be exactly 10 digits, start with 6, 7, 8, or 9, and contain only numbers." + RESET);
    } else {
        break; // Exit the loop if the phone number is valid
    }
    System.out.print(GREEN + "Enter your Phone Number: " + RESET);
    phone = sc.next();
}

            // Create Customer object
            customer = new Customer(name, phone);

            System.out.println(YELLOW+"Select Payment Method:\n1. UPI\n2. Card\n3. Cancel Booking"+RESET);

            int paymentMethodOption = sc.nextInt();
            switch (paymentMethodOption) {
                case 1:
                    paymentMethod = new UPIPayment();
                    paymentMethod.processPayment(sc);
                    printReceipt();
                    break;
                case 2:
                    paymentMethod = new CardPayment();
                    paymentMethod.processPayment(sc);
                    printReceipt();
                    break;
                case 3:
                    System.out.println(RED+"Booking cancelled."+RESET);
                    displayLocations();
                    break;
                default:
                    System.out.println(LIGHT_BLUE+"Invalid option, please try again."+RESET);
                    processPayment();
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // Clear invalid input
            processPayment();
        } catch (Exception e) {
            System.out.println(MAGENT+"An error occurred: " + e.getMessage()+RESET);
        }
    }

    // Generate Receipt
    static void printReceipt() {
	final String RESET = "\u001B[0m";
	final String WHITE = "\u001B[37m";
        System.out.println("\n\n");
        System.out.println("+----------------------------------------------------------------------------+");
        System.out.println("|                         * BOOKING RECEIPT *                                |");
        System.out.println("+----------------------------------------------------------------------------+");
        System.out.println("|                                                                            |");
        System.out.println("|  Thank you for choosing PG Booking System!                                 |");
        System.out.println("|  Your booking has been confirmed.                                          |");
        System.out.println("|                                                                            |");
        System.out.println("|  Here are your booking details:                                            |");
        System.out.println("|                                                                            |");
        System.out.printf("|  %-15s: %-55s  |\n", "Name", customer.getName()); 
        System.out.printf("|  %-15s: %-55s  |\n", "Phone", customer.getPhone()); 
        System.out.printf(WHITE+"|  %-15s: %-55s 	    |\n", "PG Name", pgName+RESET);
        System.out.printf("|  %-15s: %-55s  |\n", "Room Type", roomType);
        System.out.printf("|  %-15s: %-55s  |\n", "Total Amount", "Rs. " + totalAmount);
        System.out.printf("|  %-15s: %-55s  |\n", "Payment Method", paymentMethod.getClass().getSimpleName());
        System.out.println("|                                                                            |");
        System.out.println("|  * Facilities Included: *                                                  |");
        System.out.printf("|  %-72s      |\n", facilities);
        System.out.println("|                                                                            |");
        System.out.println("|  * Daily Food Menu: *                                                      |");
        System.out.printf("|  %-72s  |\n", "Breakfast, Lunch, Dinner");
        System.out.println("|  (Check the menu for details)                                              |");
        System.out.println("|                                                                            |");
        System.out.println("|  For any queries, contact us at:                                           |");
        System.out.printf("|  %-72s  |\n", "Email: support@pgbookingsystem.com");
        System.out.printf("|  %-72s  |\n", "Phone: +91 12345 67890");
        System.out.println("|                                                                            |");
        System.out.println("+----------------------------------------------------------------------------+");
        System.out.println("|  * Thank you for booking with us! *                                        |");
        System.out.println("|  We look forward to serving you.                                           |");
        System.out.println("+----------------------------------------------------------------------------+");
        System.out.println("\n\n");
    }
}