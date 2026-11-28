
import java.util.ArrayList;
import java.util.Scanner;

// =====================================
// 1. ABSTRACT PARENT CLASS
// =====================================

abstract class Person {

    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Encapsulation: Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Abstract methods
    public abstract void introduce();

    public abstract String interview();

}

// =====================================
// 2. INTERMEDIATE PARENT CLASS
// =====================================

abstract class SchoolCharacter extends Person {

    private String role;

    public SchoolCharacter(String name, int age, String role) {
        super(name, age);
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}

// =====================================
// 3. STUDENT CLASS
// =====================================

class Student extends SchoolCharacter {

    public Student(String name, int age) {
        super(name, age, "Student");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", a student.");
    }

    @Override
    public String interview() {

        if (getName().equals("Ali")) {
            return "I was studying in my classroom.";
        }

        if (getName().equals("Sara")) {
            return "I saw someone going towards the library.";
        }

        return "I was playing in the school ground.";
    }
}

// =====================================
// 4. TEACHER CLASS
// =====================================

class Teacher extends SchoolCharacter {

    public Teacher(String name, int age) {
        super(name, age, "Teacher");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", a teacher.");
    }

    @Override
    public String interview() {
        return "I saw Emma near the library yesterday.";
    }
}

// =====================================
// 5. LIBRARIAN CLASS
// =====================================

class Librarian extends SchoolCharacter {

    public Librarian(String name, int age) {
        super(name, age, "Librarian");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", the librarian.");
    }

    @Override
    public String interview() {
        return "I know something about the golden key.";
    }
}

// =====================================
// 6. WATCHMAN CLASS
// =====================================

class Watchman extends SchoolCharacter {

    public Watchman(String name, int age) {
        super(name, age, "Watchman");
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + ", the watchman.");
    }

    @Override
    public String interview() {
        return "I locked the main gate at 5 PM.";
    }
}

// =====================================
// 7. DETECTIVE CLASS
// =====================================

class Detective extends SchoolCharacter {

    private ArrayList<Clue> clues;

    public Detective(String name, int age) {
        super(name, age, "Detective");
        clues = new ArrayList<>();
    }

    @Override
    public void introduce() {
        System.out.println("I am Detective " + getName() + ".");
    }

    @Override
    public String interview() {
        return "I am here to solve the mystery!";
    }

    public void collectClue(Clue clue) {

        if (!clues.contains(clue)) {
            clues.add(clue);
            System.out.println("\nClue collected: " + clue.getDescription());
        } else {
            System.out.println("\nYou already collected this clue!");
        }
    }

    public void showClues() {

        System.out.println("\n========== COLLECTED CLUES ==========");

        if (clues.isEmpty()) {
            System.out.println("No clues collected yet.");
        }

        for (Clue clue : clues) {
            clue.displayClue();
        }

        System.out.println("Total clues: " + clues.size());
    }

    public int getClueCount() {
        return clues.size();
    }
}

// =====================================
// 8. CLUE CLASS
// =====================================

class Clue {

    private String description;

    public Clue(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void displayClue() {
        System.out.println("- " + description);
    }
}

// =====================================
// 9. MAIN GAME CLASS
// =====================================

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Creating objects
        Detective detective = new Detective("Alex", 25);

        Person[] suspects = {
                new Student("Ali", 17),
                new Student("Sara", 16),
                new Student("Ahmed", 17),
                new Teacher("John", 35),
                new Librarian("Emma", 30),
                new Watchman("David", 45)
        };

        // Creating clues
        Clue clue1 = new Clue(
                "The letter has handwriting similar to a library note.");

        Clue clue2 = new Clue(
                "The library register shows Emma was present.");

        Clue clue3 = new Clue(
                "A note says: 'I kept the golden key safe in the library.'");

        boolean[] interviewed = new boolean[6];

        boolean gameRunning = true;

        System.out.println("\n====================================");
        System.out.println("       THE SECRET LETTER");
        System.out.println("====================================");

        System.out.println("\nWelcome Detective Alex!");

        System.out.println("\nA mysterious letter was found.");
        System.out.println("The golden key is missing.");
        System.out.println("Your mission is to discover the truth.");

        while (gameRunning) {

            System.out.println("\n========== GAME MENU ==========");
            System.out.println("1. Interview Suspects");
            System.out.println("2. Collect Clues");
            System.out.println("3. View Collected Clues");
            System.out.println("4. Make Final Accusation");
            System.out.println("5. Exit Game");

            System.out.print("\nEnter your choice: ");

            int choice = input.nextInt();

            switch (choice) {

                // INTERVIEW SUSPECTS
                case 1:

                    System.out.println("\n========== SUSPECTS ==========");

                    for (int i = 0; i < suspects.length; i++) {

                        System.out.println(
                                (i + 1) + ". " + suspects[i].getName());
                    }

                    System.out.print("\nChoose a suspect (1-6): ");

                    int number = input.nextInt();

                    if (number >= 1 && number <= 6) {

                        int index = number - 1;

                        System.out.println("\n----------------------------");

                        suspects[index].introduce();

                        System.out.println(
                                "Statement: " + suspects[index].interview());

                        interviewed[index] = true;

                        System.out.println("----------------------------");

                    } else {
                        System.out.println("Invalid suspect number!");
                    }

                    break;

                // COLLECT CLUES
                case 2:

                    System.out.println("\n========== FIND CLUES ==========");
                    System.out.println("1. Find the handwriting note");
                    System.out.println("2. Check the library register");
                    System.out.println("3. Search the library desk");

                    System.out.print("\nChoose a clue (1-3): ");

                    int clueChoice = input.nextInt();

                    switch (clueChoice) {

                        case 1:
                            detective.collectClue(clue1);
                            break;

                        case 2:
                            detective.collectClue(clue2);
                            break;

                        case 3:
                            detective.collectClue(clue3);
                            break;

                        default:
                            System.out.println("Invalid clue number!");
                    }

                    break;

                // VIEW CLUES
                case 3:

                    detective.showClues();

                    break;

                // FINAL ACCUSATION
                case 4:

                    boolean allInterviewed = true;

                    for (boolean status : interviewed) {

                        if (!status) {
                            allInterviewed = false;
                            break;
                        }
                    }

                    if (!allInterviewed ||
                            detective.getClueCount() < 3) {

                        System.out.println(
                                "\nInterview all six suspects and collect all three clues first!");

                        break;
                    }

                    System.out.println("\n========== FINAL ACCUSATION ==========");
                    System.out.println("Who wrote the secret letter?");

                    System.out.println("1. Ali");
                    System.out.println("2. Sara");
                    System.out.println("3. Ahmed");
                    System.out.println("4. John");
                    System.out.println("5. Emma");
                    System.out.println("6. David");

                    System.out.print("\nEnter your answer: ");

                    int answer = input.nextInt();

                    if (answer == 5) {

                        System.out.println("\n====================================");
                        System.out.println("       MYSTERY SOLVED!");
                        System.out.println("====================================");

                        System.out.println(
                                "Congratulations Detective!");

                        System.out.println(
                                "Emma wrote the secret letter.");

                        System.out.println(
                                "She hid the golden key safely in the library.");

                        System.out.println(
                                "She wanted everyone to discover the old school archive.");

                        System.out.println("\nYou solved the mystery!");

                    } else if (answer >= 1 && answer <= 6) {

                        System.out.println("\nWrong accusation!");

                        System.out.println(
                                "Review your clues and try again.");

                        break;

                    } else {

                        System.out.println("Invalid choice!");
                        break;
                    }

                    gameRunning = false;

                    break;

                // EXIT
                case 5:

                    System.out.println("\nThank you for playing!");
                    System.out.println("Goodbye Detective!");

                    gameRunning = false;

                    break;

                default:

                    System.out.println("Invalid menu choice!");
            }
        }

        input.close();
    }
}
