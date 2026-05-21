package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program1
{
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        List<Person> people = new ArrayList<>();

        people.add(new Person("Marcus", "Johnson", 28));
        people.add(new Person("Aaliyah", "Smith", 22));
        people.add(new Person("David", "Brown", 35));
        people.add(new Person("Jasmine", "Williams", 31));
        people.add(new Person("Chris", "Davis", 19));
        people.add(new Person("Tiana", "Moore", 26));
        people.add(new Person("Andre", "Taylor", 41));
        people.add(new Person("Maya", "Anderson", 24));
        people.add(new Person("Jordan", "Thomas", 33));
        people.add(new Person("Nia", "Jackson", 29));

        System.out.println("Enter a name to search for: ");
        String searchTerm = userInput.nextLine().trim();

        System.out.println("These are the matches:");

        for (Person person : people)
        {
            if (person.getFirstName().equalsIgnoreCase(searchTerm)
                    || person.getLastName().equalsIgnoreCase(searchTerm))
            {
                System.out.println(person.getFirstName() + " " + person.getLastName());
            }

        }

        int totalAge = 0;
        int oldestAge = people.getFirst().getAge();
        int youngestAge = people.getFirst().getAge();

        for (Person person : people)
        {
            int currentAge = person.getAge();

            // add each person in the list to calculate the total age
            totalAge += currentAge;

            // this checks if the persons age is greater than value of oldest age
            if (currentAge > oldestAge)
            {
                oldestAge = currentAge;
            }

            // this checks if the persons age is less than the current age
            if (currentAge < youngestAge)
            {
                youngestAge = currentAge;
            }


        }

        double averageAge = totalAge / people.size();

        System.out.printf("The average age of people are: %.1f\n", averageAge);
        System.out.println("The oldest age: is " + oldestAge);
        System.out.println("The youngest age: is " + youngestAge);
    }
}
