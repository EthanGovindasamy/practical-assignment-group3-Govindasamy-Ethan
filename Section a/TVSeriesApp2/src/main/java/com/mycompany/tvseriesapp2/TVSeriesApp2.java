package com.mycompany.tvseriesapp2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class TVSeriesApp2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<SeriesModel> seriesList = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("LATEST SERIES - 2025");
            System.out.println("**********");
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String choice = sc.nextLine();
            if (!choice.equals("1")) {
                System.out.println("Application exited.");
                break;
            }
            showMenu();
        }
    }

    public static void showMenu() {
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application");
            System.out.print("Choice: ");
            String input = sc.nextLine();

            switch (input) {
                case "1": captureSeries(); break;
                case "2": searchSeries(); break;
                case "3": updateSeries(); break;
                case "4": deleteSeries(); break;
                case "5": printReport(); break;
                case "6": exitApplication(); break;
                default: System.out.println("Invalid option. Try again."); break;
            }
        }
    }

    public static void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("********");

        System.out.print("Enter the series id: ");
        String id = sc.nextLine();

        System.out.print("Enter the series name: ");
        String name = sc.nextLine();

        int age;
        while (true) {
            try {
                System.out.print("Enter the series age restriction: ");
                age = Integer.parseInt(sc.nextLine());
                if (age < 2 || age > 18) {
                    System.out.println("You have entered an incorrect series age!!!");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
        }

        int episodes;
        while (true) {
            try {
                System.out.print("Enter the number of episodes: ");
                episodes = Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number of episodes, try again!");
            }
        }

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    public static void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = sc.nextLine();

        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                found = s;
                break;
            }
        }

        if (found != null) {
            System.out.println("\n" + found);
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public static void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = sc.nextLine();

        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                found = s;
                break;
            }
        }

        if (found != null) {
            System.out.print("Enter the new series name: ");
            found.SeriesName = sc.nextLine();

            int age;
            while (true) {
                try {
                    System.out.print("Enter the age restriction: ");
                    age = Integer.parseInt(sc.nextLine());
                    if (age < 2 || age > 18) {
                        System.out.println("You have entered an incorrect series age!!!");
                        continue;
                    }
                    found.SeriesAge = age;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            }

            int episodes;
            while (true) {
                try {
                    System.out.print("Enter the number of episodes: ");
                    episodes = Integer.parseInt(sc.nextLine());
                    found.SeriesNumberOfEpisodes = episodes;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number of episodes, try again!");
                }
            }

            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public static void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = sc.nextLine();

        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                found = s;
                break;
            }
        }

        if (found != null) {
            System.out.print("Are you sure you want to delete series " + id + " from the system? (Y/n): ");
            String confirm = sc.nextLine();
            if (confirm.equalsIgnoreCase("Y")) {
                seriesList.remove(found);
                System.out.println("Series with Series Id: " + id + " was deleted!");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public static void printReport() {
        System.out.println("\nSeries Report - 2025");
        System.out.println("----------------------");
        if (seriesList.isEmpty()) {
            System.out.println("No series captured yet.");
        } else {
            for (SeriesModel s : seriesList) {
                System.out.println(s);
                System.out.println("----------------------");
            }
        }
    }

    public static void exitApplication() {
        System.out.println("Application closed.");
        System.exit(0);
    }

    // ✅ Added nested class here
    public static class SeriesModel {
        public String SeriesId;
        public String SeriesName;
        public int SeriesAge;
        public int SeriesNumberOfEpisodes;

        public SeriesModel(String id, String name, int age, int episodes) {
            this.SeriesId = id;
            this.SeriesName = name;
            this.SeriesAge = age;
            this.SeriesNumberOfEpisodes = episodes;
        }

        @Override
        public String toString() {
            return "SERIES ID: " + SeriesId + "\n" +
                   "SERIES NAME: " + SeriesName + "\n" +
                   "SERIES AGE RESTRICTION: " + SeriesAge + "\n" +
                   "SERIES NUMBER OF EPISODES: " + SeriesNumberOfEpisodes;
        }
    }
}
