package com.pluralsight;

import Models.Actor;
import Models.Film;
import db.DataManager;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        BasicDataSource dataSource = new BasicDataSource();

        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        try (Scanner myScanner = new Scanner(System.in)) {
            DataManager dataManager = new DataManager(dataSource);

            System.out.println("Enter the first name of the actor:");
            String userInputMovieActorFirstName = myScanner.nextLine().trim();

            System.out.println("\nEnter the last name of the actor:");
            String userInputMovieActorLastName = myScanner.nextLine().trim();

            List<Actor> actorList = dataManager.getActorsByName(userInputMovieActorFirstName, userInputMovieActorLastName);
            if (!actorList.isEmpty()) {
                actorList.forEach(System.out::println);
            } else {
                System.out.println();
            }

            System.out.println("Enter the actor's id to display movie names:");
            int userInputActorID = myScanner.nextInt();
            myScanner.nextLine();

            List<Film> filmList = dataManager.getFilmByActorID(userInputActorID);
            if (!filmList.isEmpty()) {
                filmList.forEach(System.out::println);
            }
        } catch (Exception ex) {
            System.out.println("Error on inputs");
            System.out.println(ex.getMessage());
        }
    }
}
