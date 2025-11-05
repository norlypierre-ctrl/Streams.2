package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Person> people = new ArrayList<>();

        people.add(new Person("Emma", "Watson", 34));
        people.add(new Person("Daniel", "Radcliffe", 36));
        people.add(new Person("Rupert", "Grint", 36));
        people.add(new Person("Keanu", "Reeves", 61));
        people.add(new Person("Will", "Smith", 57));
        people.add(new Person("Jackie", "Chan", 71));
        people.add(new Person("Dwayne", "Johnson", 53));
        people.add(new Person("Scarlett", "Johansson", 41));
        people.add(new Person("Zendaya", "Coleman", 29));
        people.add(new Person("Tom", "Holland", 29));


        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine().trim().toLowerCase();

        List<Person> matchedPeople = people.stream()
                .filter(p -> p.getFirstName().toLowerCase().contains(searchName)
                        || p.getLastName().toLowerCase().contains(searchName))
                .collect(Collectors.toList());

        System.out.println("\nPeople that match your search:");
        matchedPeople.forEach(p ->
                System.out.println(p.getFirstName() + " " + p.getLastName()));

        int totalAge = people.stream()
                .map(Person::getAge)
                .reduce(0, Integer::sum);

        double averageAge = (double) totalAge / people.size();
        System.out.printf("\nAverage Age: %.2f\n", averageAge);

        int oldestAge = people.stream()
                .map(Person::getAge)
                .max(Integer::compare)
                .orElse(0);

        int youngestAge = people.stream()
                .map(Person::getAge)
                .max(Integer::compare)
                .orElse(0);

        System.out.println("Oldest Age: " + oldestAge);
        System.out.println("Youngest Age: " + youngestAge);
    }

//
//        for (Person p : people) {
//            totalAge += p.getAge();
//
//            if (p.getAge() > oldest) {
//                oldest = p.getAge();
//            }
//
//            if (p.getAge() < youngest) {
//                youngest = p.getAge();
//            }
//        }
//
//        double averageAge = (double) totalAge / people.size();
//
//
//        System.out.println("Oldest Age: " + oldest);
//        System.out.println("Youngest Age: " + youngest);
//    }
}