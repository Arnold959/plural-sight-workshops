package DataProcessingStreams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Program {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create a list of people
        List<Person> people = new ArrayList<>();

        // Add 10 people to the list
        people.add(new Person("John", "Smith", 25));
        people.add(new Person("Mary", "Johnson", 30));
        people.add(new Person("Peter", "Brown", 45));
        people.add(new Person("Jane", "Wilson", 22));
        people.add(new Person("James", "Davis", 35));
        people.add(new Person("Sarah", "Miller", 28));
        people.add(new Person("Michael", "Taylor", 50));
        people.add(new Person("Jennifer", "Anderson", 19));
        people.add(new Person("David", "Thomas", 40));
        people.add(new Person("Jessica", "Moore", 32));

        // STEP 1: Search for a name using stream and filter

        System.out.print("Enter a name to search: ");
        String searchName = scanner.nextLine();

        // Filter people whose first or last name contains the search text
        List<Person> results = people.stream()
                .filter(person ->
                        person.getFirstName().toLowerCase()
                                .contains(searchName.toLowerCase())
                                ||
                                person.getLastName().toLowerCase()
                                        .contains(searchName.toLowerCase()))
                .collect(Collectors.toList());

        // Display matching names
        System.out.println("\nSearch Results:");

        if (results.isEmpty()) {
            System.out.println("No matching names found.");
        } else {
            results.forEach(person ->
                    System.out.println(person.getFirstName()
                            + " " + person.getLastName()));
        }

        // STEP 2: Calculate average age using map and reduce

        // Convert each person into their age, then add the ages
        int totalAge = people.stream()
                .map(person -> person.getAge())
                .reduce(0, (a, b) -> a + b);

        // Calculate average age
        double averageAge = (double) totalAge / people.size();

        System.out.println("\nAverage Age: " + averageAge);

        // STEP 3: Find oldest and youngest ages using streams

        // Find the highest age
        int oldestAge = people.stream()
                .map(person -> person.getAge())
                .max(Integer::compareTo)
                .orElse(0);

        // Find the lowest age
        int youngestAge = people.stream()
                .map(person -> person.getAge())
                .min(Integer::compareTo)
                .orElse(0);

        // Display results
        System.out.println("Oldest Age: " + oldestAge);
        System.out.println("Youngest Age: " + youngestAge);

        scanner.close();
    }
}
