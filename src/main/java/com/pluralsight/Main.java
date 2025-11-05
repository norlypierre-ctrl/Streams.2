package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Person> people = new ArrayList<>();

        people.add(new Person("John", "Smith", 21));
        people.add(new Person("Emily", "Brown", 19));
        people.add(new Person("Michael", "Johnson", 25));
        people.add(new Person("Sarah", "Davis", 30));
        people.add(new Person("David", "Martinez", 28));
        people.add(new Person("Ava", "Miller", 22));
        people.add(new Person("Sophia", "Wilson", 26));
        people.add(new Person("James", "Clark", 31));
        people.add(new Person("Olivia", "Moore", 24));
        people.add(new Person("Daniel", "Taylor", 27));


        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine().trim().toLowerCase();

        List<Person> matchedPeople =
                people.stream()
                        .filter(p ->  p.getFirstName().toLowerCase().contains(searchName) ||
                                p.getLastName().toLowerCase().contains(searchName))
                                .collect(Collectors.toList());

        System.out.println("\nPeople that match your search:");
        matchedPeople.forEach();
            System.out.println(p.getFirstName() + " " + p.getLastName());
        }


        int totalAge = 0;
        int oldest = Integer.MIN_VALUE;
        int youngest = Integer.MAX_VALUE;

        for (Person p : people) {
            totalAge += p.getAge();

            if (p.getAge() > oldest) {
                oldest = p.getAge();
            }

            if (p.getAge() < youngest) {
                youngest = p.getAge();
            }
        }

        double averageAge = (double) totalAge / people.size();

        System.out.printf("\nAverage Age: %.2f\n", averageAge);
        System.out.println("Oldest Age: " + oldest);
        System.out.println("Youngest Age: " + youngest);
    }
}