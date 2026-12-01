package DataProcessing;


import java.util.ArrayList;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // STEP 1: Create a list of 10 people
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Person("John", "Smith", 25));
        people.add(new Person("Mary", "Johnson", 30));
        people.add(new Person("Peter", "Brown", 45));
        people.add(new Person("Jane", "Smith", 22));
        people.add(new Person("David", "Wilson", 35));
        people.add(new Person("Sarah", "Davis", 28));
        people.add(new Person("James", "Miller", 50));
        people.add(new Person("Grace", "Taylor", 19));
        people.add(new Person("John", "Anderson", 40));
        people.add(new Person("Alice", "White", 32));

        // STEP 2: Ask the user for a name
        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine();

        // Create a new list for matching people
        ArrayList<Person> matches = new ArrayList<>();

        // Loop through the original list
        for (int i = 0; i < people.size(); i++) {

            Person person = people.get(i);

            // Check first name or last name
            if (person.getFirstName().equalsIgnoreCase(searchName)
                    || person.getLastName().equalsIgnoreCase(searchName)) {

                matches.add(person);
            }
        }

        // Display matching people
        System.out.println("\nSearch Results:");

        if (matches.size() == 0) {
            System.out.println("No matching people found.");
        } else {

            for (int i = 0; i < matches.size(); i++) {

                Person person = matches.get(i);

                System.out.println(person.getFirstName() + " "
                        + person.getLastName());
            }
        }

        // STEP 3: Calculate average age
        int totalAge = 0;

        // Start with the age of the first person
        int oldestAge = people.get(0).getAge();
        int youngestAge = people.get(0).getAge();

        // Loop through all people
        for (int i = 0; i < people.size(); i++) {

            int age = people.get(i).getAge();

            // Add ages together
            totalAge += age;

            // Find oldest age
            if (age > oldestAge) {
                oldestAge = age;
            }

            // Find youngest age
            if (age < youngestAge) {
                youngestAge = age;
            }
        }

        // Calculate average
        double averageAge = (double) totalAge / people.size();

        // Display results
        System.out.println("\nAge Statistics:");
        System.out.println("Average Age: " + averageAge);
        System.out.println("Oldest Age: " + oldestAge);
        System.out.println("Youngest Age: " + youngestAge);

        scanner.close();
    }
}
