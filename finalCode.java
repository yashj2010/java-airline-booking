import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

// holds everything so we can save/load in one JSON
class DataWrapper {
    Person[] people;
    Plane[] planes;
    Journey[] journeys;

    public DataWrapper(Person[] people, Plane[] planes, Journey[] journeys) {
        this.people = people;
        this.planes = planes;
        this.journeys = journeys;
    }
}

public class finalCode {
    static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    static Scanner sc = new Scanner(System.in);
    static Person[] people;
    static Plane[] planes;
    static Journey[] journeys;

    // simple admin password
    static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {
        // Example data (left commented)
        // Person[] people = { new Person("Alice", 25, "pass1", "alice@mail.com", "1111111111") };
        // Plane[] planes = { new Plane("Boeing", "XY123", 4, 6, 1, 100, 200, 50) };
        // Journey[] journeys = { new Journey(800, 120, "XY123", "Mumbai", "Delhi","4/10/24") };
        // saveJson("data.json", people, planes, journeys);

        // load from file; if file missing/empty, start with empty arrays
        DataWrapper loaded = loadJson("data.json");
        if (loaded == null) {
            people = new Person[0];
            planes = new Plane[0];
            journeys = new Journey[0];
        } else {
            people   = (loaded.people   != null) ? loaded.people   : new Person[0];
            planes   = (loaded.planes   != null) ? loaded.planes   : new Plane[0];
            journeys = (loaded.journeys != null) ? loaded.journeys : new Journey[0];
        }

        // quick print to see what we loaded
        // System.out.println("Loaded people:");
        // for (Person p : people) p.printDetails();

        // System.out.println("\nLoaded Planes:");
        // for (Plane pl : planes) pl.printDetails();

        // System.out.println("\nLoaded Journeys:");
        // for (Journey j : journeys) j.printDetails();

        homePage();
    }

    // save all arrays to one JSON file
    public static void saveJson(String filename, Person[] people, Plane[] planes, Journey[] journeys) {
        DataWrapper wrapper = new DataWrapper(people, planes, journeys);
        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(wrapper, writer);
            System.out.println("Data saved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // load arrays back from file
    public static DataWrapper loadJson(String filename) {
        try (FileReader reader = new FileReader(filename)) {
            return gson.fromJson(reader, DataWrapper.class);
        } catch (IOException e) {
            // file might not exist yet, that's fine
            return null;
        }
    }

    // main menu
    public static void homePage(){
        int choice=0;
        while (true){
            while(true){
                System.out.println("Welcome User");
                System.out.println("1: User Login");
                System.out.println("2: Create User Account");
                System.out.println("3: Admin Login");
                System.out.println("4: Exit");
                try {
                    choice = sc.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("invalid input");
                    sc.nextLine();
                }
            }

            switch (choice) {
                case 1:
                    System.out.println("User Login");
                    userLogin();
                    break;
                case 2:
                    System.out.println("Create User Account");
                    newAccount();
                    break;
                case 3:
                    System.out.println("Admin Login");
                    // ask for admin password first
                    if (adminLogin()) {
                        adminScreen();
                    } else {
                        System.out.println("Returning to home.");
                    }
                    break;
                case 4:
                    System.out.println("Exit");
                    return;
                default:
                    System.out.println("invalid input");
                    break;
            }
        }
    }

    // small admin password prompt (3 tries)
    public static boolean adminLogin() {
        sc.nextLine(); // clear newline after menu choice
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter Admin Password: ");
            String pwd = sc.nextLine().trim();
            if (pwd.isEmpty()) {
                System.out.println("Invalid input. Please enter a password.");
                continue;
            }
            if (pwd.equals(ADMIN_PASSWORD)) {
                System.out.println("Access granted.");
                return true;
            } else {
                System.out.println("Wrong password.");
                attempts++;
            }
        }
        System.out.println("Too many attempts.");
        return false;
    }

    // user flow (login + book/cancel/delete)
    public static void userLogin() {
        sc.nextLine(); // clear buffer

        // email input check
        String email;
        while (true) {
            System.out.print("Enter User Email: ");
            email = sc.nextLine().trim();
            if (!email.isEmpty() && email.contains("@") && email.contains(".")) break;
            System.out.println("Invalid input. Please enter a valid email:");
        }

        // password input check
        String password;
        while (true) {
            System.out.print("Enter Password: ");
            password = sc.nextLine().trim();
            if (!password.isEmpty()) break;
            System.out.println("Invalid input. Please enter a valid password:");
        }

        // LINEAR SEARCH: FIND USER BY EMAIL + PASSWORD
        Person currentUser = null;
        for (Person p : people) {
            if (p.getEmail().equalsIgnoreCase(email) && p.getPassword().equals(password)) {
                currentUser = p;
                break;
            }
        }

        if (currentUser == null) {
            System.out.println("Invalid email or password.");
            return;
        }

        System.out.println("\nWelcome, " + currentUser.getName());
        int choice = 0;

        while (true) {
            System.out.println("\nUser Menu:");
            System.out.println("1. Book Flight");
            System.out.println("2. Cancel Flight");
            System.out.println("3. Delete Account");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    // booking: pick route
                    System.out.print("From: ");
                    String from = sc.nextLine().trim();
                    System.out.print("To: ");
                    String to = sc.nextLine().trim();

                    // filter journeys by route
                    Journey[] available = Arrays.stream(journeys)
                        .filter(j -> j.getLocationFrom().equalsIgnoreCase(from)
                                  && j.getLocationTo().equalsIgnoreCase(to))
                        .toArray(Journey[]::new);

                    // BUBBLE SORT: SORT AVAILABLE FLIGHTS BY START TIME
                    for (int i = 0; i < available.length - 1; i++) {
                        for (int j = 0; j < available.length - i - 1; j++) {
                            if (available[j].getStartTime() > available[j + 1].getStartTime()) {
                                Journey temp = available[j];
                                available[j] = available[j + 1];
                                available[j + 1] = temp;
                            }
                        }
                    }

                    if (available.length == 0) {
                        System.out.println("No flights available for this route.");
                        break;
                    }

                    // show choices
                    System.out.println("Available flights (sorted by start time):");
                    for (int i = 0; i < available.length; i++) {
                        System.out.println((i + 1) + ". " + available[i].getPlaneNumber() +
                                " | Date: " + available[i].getDate() +
                                " | Start: " + available[i].getStartTime());
                    }

                    // choose one
                    int sel = -1;
                    while (true) {
                        try {
                            System.out.print("Select flight: ");
                            sel = sc.nextInt() - 1;
                            sc.nextLine();
                            if (sel >= 0 && sel < available.length) break;
                            System.out.println("Invalid selection. Enter a number between 1 and " + available.length + ".");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid number.");
                            sc.nextLine();
                        }
                    }

                    // LINEAR SEARCH: FIND THE PLANE OBJECT FOR THE SELECTED FLIGHT
                    Plane selectedPlane = null;
                    for (Plane pl : planes)
                        if (pl.getplaneNumber().equals(available[sel].getPlaneNumber()))
                            selectedPlane = pl;

                    if (selectedPlane == null) {
                        System.out.println("Plane not found.");
                        break;
                    }

                    // seat pick with bounds check
                    int row = -1, col = -1;
                    while (true) {
                        try {
                            System.out.println("Enter seat row (0–" + (selectedPlane.getSeats().length - 1) + "): ");
                            row = sc.nextInt();
                            System.out.println("Enter seat column (0–" + (selectedPlane.getSeats()[0].length - 1) + "): ");
                            col = sc.nextInt();
                            sc.nextLine();

                            if (row >= 0 && row < selectedPlane.getSeats().length &&
                                col >= 0 && col < selectedPlane.getSeats()[0].length) {
                                break;
                            } else {
                                System.out.println("Invalid seat coordinates. Please try again.");
                            }
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter numbers only.");
                            sc.nextLine();
                        }
                    }

                    Seat seat = selectedPlane.getSeats()[row][col];
                    if (seat.getPersonBooked() != 0) {
                        System.out.println("Seat already booked.");
                        break;
                    }

                    // booking id: use phone hash (simple for school project)
                    seat.setPersonBooked(currentUser.getPhoneNumber().hashCode());
                    System.out.println("Seat booked successfully for " + currentUser.getName());
                    System.out.println("Total price: ₹" + seat.getSeatPrice());
                    saveJson("data.json", people, planes, journeys);
                    break;

                case 2:
                    // cancel any seat on a given plane for this user
                    String cancelPlane;
                    while (true) {
                        System.out.print("Enter plane number to cancel: ");
                        cancelPlane = sc.nextLine().trim();
                        if (!cancelPlane.isEmpty()) break;
                        System.out.println("Invalid input. Plane number cannot be empty.");
                    }

                    // LINEAR SEARCH: FIND PLANE BY NUMBER THEN CLEAR THIS USER'S SEATS
                    boolean found = false;
                    for (Plane pl : planes) {
                        if (pl.getplaneNumber().equals(cancelPlane)) {
                            for (Seat[] rowSeats : pl.getSeats()) {
                                for (Seat s : rowSeats) {
                                    if (s.getPersonBooked() == currentUser.getPhoneNumber().hashCode()) {
                                        s.setPersonBooked(0);
                                        found = true;
                                    }
                                }
                            }
                        }
                    }
                    if (found) {
                        System.out.println("Booking canceled.");
                        saveJson("data.json", people, planes, journeys);
                    } else {
                        System.out.println("No booking found for your account.");
                    }
                    break;

                case 3:
                    // delete account + free all their seats
                    String confirm;
                    while (true) {
                        System.out.print("Are you sure you want to delete your account? (yes/no): ");
                        confirm = sc.nextLine().trim().toLowerCase();
                        if (confirm.equals("yes") || confirm.equals("no")) break;
                        System.out.println("Invalid input. Please enter 'yes' or 'no'.");
                    }

                    if (confirm.equals("yes")) {
                        final String emailToDelete = currentUser.getEmail();
                        final int bookingId = currentUser.getPhoneNumber().hashCode();

                        // free all seats this user booked
                        for (Plane pl : planes) {
                            for (Seat[] rowSeats : pl.getSeats()) {
                                for (Seat s : rowSeats) {
                                    if (s.getPersonBooked() == bookingId) s.setPersonBooked(0);
                                }
                            }
                        }

                        // remove from people[] (stream used here)
                        people = Arrays.stream(people)
                                .filter(p -> !p.getEmail().equalsIgnoreCase(emailToDelete))
                                .toArray(Person[]::new);

                        saveJson("data.json", people, planes, journeys);
                        System.out.println("Your account has been deleted successfully.");
                        return; // leave after deletion
                    } else {
                        System.out.println("Account deletion canceled.");
                    }
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid option. Please enter 1–4.");
            }
        }
    }

    // create a new user with simple checks
    public static void newAccount() {
        System.out.println("Name: ");
        sc.nextLine(); // clear leftover newline
        String name;
        while (true) {
            name = sc.nextLine().trim();
            if (!name.isEmpty()) break;
            System.out.println("Invalid input. Please enter a valid name:");
        }

        System.out.println("Password: ");
        String password;
        while (true) {
            password = sc.nextLine().trim();
            if (!password.isEmpty()) break;
            System.out.println("Invalid input. Please enter a valid password:");
        }

        System.out.println("Age: ");
        int age = 0;
        while (true) {
            try {
                age = sc.nextInt();
                sc.nextLine(); // consume newline
                if (age > 0) break;
                System.out.println("Invalid input. Please enter a valid age:");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid age:");
                sc.nextLine();
            }
        }

        System.out.println("Email: ");
        String email;
        while (true) {
            email = sc.nextLine().trim();
            if (!email.isEmpty()) break;
            System.out.println("Invalid input. Please enter a valid email:");
        }

        System.out.println("Phone Number: ");
        long phoneNumber;
        while (true) {
            try {
                phoneNumber = sc.nextLong();
                sc.nextLine(); // consume newline
                if (phoneNumber >= 1000000000L && phoneNumber <= 9999999999L) break;
                System.out.println("Enter valid 10-digit number:");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter numbers only:");
                sc.nextLine();
            }
        }

        // add to array
        String stringPhoneNumber = String.valueOf(phoneNumber);
        Person newPerson = new Person(name, age, password, email, stringPhoneNumber);

        System.out.println("\nYour Account Details:");
        newPerson.printDetails();

        Person[] updatedPeople = new Person[people.length + 1];
        for (int i = 0; i < people.length; i++) {
            updatedPeople[i] = people[i];
        }
        updatedPeople[people.length] = newPerson;
        people = updatedPeople;

        saveJson("data.json", people, planes, journeys);
        System.out.println("Account created and saved successfully.");
    }

    // admin menu (protected by password from homePage)
    public static void adminScreen() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add New Flight");
            System.out.println("2. Delete Flight");
            System.out.println("3. Create Journey");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;
            while (true) {
                try {
                    choice = sc.nextInt();
                    sc.nextLine(); // consume newline
                    if (choice >= 1 && choice <= 4) break;
                    System.out.println("Invalid input. Please enter a number between 1 and 4:");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number between 1 and 4:");
                    sc.nextLine();
                }
            }

            switch (choice) {
                case 1: {
                    // add a new plane
                    System.out.println("\nAdd New Flight:");

                    String planeModel;
                    while (true) {
                        System.out.print("Plane Model: ");
                        planeModel = sc.nextLine().trim();
                        if (!planeModel.isEmpty()) break;
                        System.out.println("Invalid input. Please enter a valid plane model:");
                    }

                    String planeNumber;
                    while (true) {
                        System.out.print("Plane Number: ");
                        planeNumber = sc.nextLine().trim();
                        if (planeNumber.isEmpty()) {
                            System.out.println("Invalid input. Plane number cannot be empty.");
                            continue;
                        }
                        if (isPlaneNumberUnique(planeNumber)) break;
                        System.out.println("Plane number already exists. Enter a unique plane number:");
                    }

                    int seatingRows = 0;
                    while (true) {
                        try {
                            System.out.print("Seating Rows (integer > 0): ");
                            seatingRows = sc.nextInt();
                            sc.nextLine();
                            if (seatingRows > 0) break;
                            System.out.println("Rows must be > 0.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid integer:");
                            sc.nextLine();
                        }
                    }

                    int seatingCols = 0;
                    while (true) {
                        try {
                            System.out.print("Seating Columns (integer > 0): ");
                            seatingCols = sc.nextInt();
                            sc.nextLine();
                            if (seatingCols > 0) break;
                            System.out.println("Columns must be > 0.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid integer:");
                            sc.nextLine();
                        }
                    }

                    int businessRows = 0;
                    while (true) {
                        try {
                            System.out.print("Business Class Rows (>= 0 and <= Seating Rows): ");
                            businessRows = sc.nextInt();
                            sc.nextLine();
                            if (businessRows >= 0 && businessRows <= seatingRows) break;
                            System.out.println("Business rows must be between 0 and " + seatingRows + ".");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid integer:");
                            sc.nextLine();
                        }
                    }

                    double econPrice = 0, bizPrice = 0, costPerKm = 0;

                    while (true) {
                        try {
                            System.out.print("Economy Seat Price (> 0): ");
                            econPrice = sc.nextDouble();
                            sc.nextLine();
                            if (econPrice > 0) break;
                            System.out.println("Price must be > 0.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid number:");
                            sc.nextLine();
                        }
                    }

                    while (true) {
                        try {
                            System.out.print("Business Seat Price (> 0): ");
                            bizPrice = sc.nextDouble();
                            sc.nextLine();
                            if (bizPrice > 0) break;
                            System.out.println("Price must be > 0.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid number:");
                            sc.nextLine();
                        }
                    }

                    while (true) {
                        try {
                            System.out.print("Cost per Km (> 0): ");
                            costPerKm = sc.nextDouble();
                            sc.nextLine();
                            if (costPerKm > 0) break;
                            System.out.println("Cost must be > 0.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid number:");
                            sc.nextLine();
                        }
                    }

                    Plane newPlane = new Plane(planeModel, planeNumber, seatingRows, seatingCols,
                            businessRows, econPrice, bizPrice, costPerKm);

                    Plane[] updatedPlanes = Arrays.copyOf(planes, planes.length + 1);
                    updatedPlanes[planes.length] = newPlane;
                    planes = updatedPlanes;

                    saveJson("data.json", people, planes, journeys);
                    System.out.println("Flight added successfully.");
                    break;
                }

                case 2: {
                    // delete a plane + its journeys
                    System.out.println("\nDelete Flight:");
                    String planeNumber;
                    while (true) {
                        System.out.print("Enter Plane Number to delete: ");
                        planeNumber = sc.nextLine().trim();
                        if (!planeNumber.isEmpty()) break;
                        System.out.println("Invalid input. Plane number cannot be empty.");
                    }

                    // LINEAR SEARCH: FIND THE INDEX OF THE PLANE TO DELETE
                    int idx = -1;
                    for (int i = 0; i < planes.length; i++) {
                        if (planes[i].getplaneNumber().equalsIgnoreCase(planeNumber)) {
                            idx = i;
                            break;
                        }
                    }

                    if (idx == -1) {
                        System.out.println("Plane not found.");
                        break;
                    }

                    String confirm;
                    while (true) {
                        System.out.print("Are you sure you want to delete this flight (and its journeys)? (yes/no): ");
                        confirm = sc.nextLine().trim().toLowerCase();
                        if (confirm.equals("yes") || confirm.equals("no")) break;
                        System.out.println("Invalid input. Please enter 'yes' or 'no'.");
                    }
                    if (confirm.equals("no")) {
                        System.out.println("Deletion canceled.");
                        break;
                    }

                    // remove the plane
                    Plane[] newPlanes = new Plane[planes.length - 1];
                    int p = 0;
                    for (int i = 0; i < planes.length; i++) {
                        if (i != idx) newPlanes[p++] = planes[i];
                    }
                    planes = newPlanes;

                    // and remove its journeys
                    final String deletePlaneNum = planeNumber;
                    int before = journeys.length;
                    journeys = Arrays.stream(journeys)
                            .filter(j -> !j.getPlaneNumber().equalsIgnoreCase(deletePlaneNum))
                            .toArray(Journey[]::new);
                    int removedJourneys = before - journeys.length;

                    saveJson("data.json", people, planes, journeys);
                    System.out.println("Flight deleted. Removed " + removedJourneys + " associated journey(s).");
                    break;
                }

                case 3: {
                    // create a journey if the plane is free then
                    System.out.println("\nCreate Journey:");

                    String planeNumber;
                    while (true) {
                        System.out.print("Plane Number: ");
                        planeNumber = sc.nextLine().trim();
                        if (planeNumber.isEmpty()) {
                            System.out.println("Invalid input. Plane number cannot be empty.");
                            continue;
                        }
                        if (planeExists(planeNumber)) break;
                        System.out.println("Plane not found. Please enter an existing plane number:");
                    }

                    String from, to;
                    while (true) {
                        System.out.print("From: ");
                        from = sc.nextLine().trim();
                        if (!from.isEmpty()) break;
                        System.out.println("Invalid input. 'From' cannot be empty.");
                    }
                    while (true) {
                        System.out.print("To: ");
                        to = sc.nextLine().trim();
                        if (!to.isEmpty()) break;
                        System.out.println("Invalid input. 'To' cannot be empty.");
                    }

                    String date;
                    while (true) {
                        System.out.print("Date (dd/MM/yyyy or d/M/yy): ");
                        date = sc.nextLine().trim();
                        if (!date.isEmpty()) break;
                        System.out.println("Invalid input. Please enter a valid date string.");
                    }

                    int startTime = 0;
                    while (true) {
                        try {
                            System.out.print("Start Time (HHmm, e.g., 0930): ");
                            startTime = sc.nextInt();
                            sc.nextLine();
                            if (isValidHHmm(startTime)) break;
                            System.out.println("Invalid time. Use HHmm format (0000–2359) with minutes < 60.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a 4-digit number in HHmm:");
                            sc.nextLine();
                        }
                    }

                    int durationMins = 0;
                    while (true) {
                        try {
                            System.out.print("Journey Time (minutes > 0): ");
                            durationMins = sc.nextInt();
                            sc.nextLine();
                            if (durationMins > 0) break;
                            System.out.println("Duration must be > 0.");
                        } catch (Exception e) {
                            System.out.println("Invalid input. Please enter a valid integer:");
                            sc.nextLine();
                        }
                    }

                    // LINEAR SEARCH: SCAN JOURNEYS OF THIS PLANE/DATE TO CHECK OVERLAP
                    if (!isPlaneFree(planeNumber, date, startTime, durationMins)) {
                        System.out.println("Error: This plane is already scheduled at that time on " + date + ".");
                        break;
                    }

                    Journey newJourney = new Journey(startTime, durationMins, planeNumber, from, to, date);
                    Journey[] updatedJourneys = Arrays.copyOf(journeys, journeys.length + 1);
                    updatedJourneys[journeys.length] = newJourney;
                    journeys = updatedJourneys;

                    saveJson("data.json", people, planes, journeys);
                    System.out.println("Journey created successfully.");
                    break;
                }

                case 4:
                    return;

                default:
                    System.out.println("Invalid input.");
            }
        }
    }

    /* --------- helpers (small and simple) --------- */

    // LINEAR SEARCH: CHECK IF A PLANE NUMBER IS UNIQUE
    private static boolean isPlaneNumberUnique(String planeNumber) {
        for (Plane pl : planes) {
            if (pl.getplaneNumber().equalsIgnoreCase(planeNumber)) return false;
        }
        return true;
    }

    // LINEAR SEARCH: CHECK IF A PLANE EXISTS
    private static boolean planeExists(String planeNumber) {
        for (Plane pl : planes) {
            if (pl.getplaneNumber().equalsIgnoreCase(planeNumber)) return true;
        }
        return false;
    }

    private static boolean isValidHHmm(int hhmm) {
        if (hhmm < 0 || hhmm > 2359) return false;
        int mins = hhmm % 100;
        int hrs = hhmm / 100;
        return hrs >= 0 && hrs <= 23 && mins >= 0 && mins <= 59;
    }

    private static int hhmmToMinutes(int hhmm) {
        int hrs = hhmm / 100;
        int mins = hhmm % 100;
        return hrs * 60 + mins;
    }

    // LINEAR SEARCH: CHECK PLANE AVAILABILITY BY SCANNING JOURNEYS ON SAME DATE
    private static boolean isPlaneFree(String planeNumber, String date, int startHHmm, int durationMins) {
        int start1 = hhmmToMinutes(startHHmm);
        int end1 = start1 + durationMins;

        for (Journey j : journeys) {
            if (j.getPlaneNumber().equalsIgnoreCase(planeNumber)
                    && j.getDate().equals(date)) {
                int start2 = hhmmToMinutes(j.getStartTime());
                int end2 = start2 + j.getJourneyTime();

                // overlap happens if each starts before the other ends
                if (start1 < end2 && start2 < end1) return false;
            }
        }
        return true;
    }
}





