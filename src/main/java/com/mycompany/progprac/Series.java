package com.mycompany.progprac;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Series {
    private final List<SeriesModel> seriesList = new ArrayList<>();
    private final Scanner scanner;

    public Series(Scanner scanner) {
        this.scanner = scanner;
    }

    public static boolean isNumeric(String s) {
        if (s == null || s.trim().isEmpty()) return false;
        for (char c : s.trim().toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    public static boolean isValidAgeRestriction(String ageStr) {
        if (!isNumeric(ageStr)) return false;
        int age = Integer.parseInt(ageStr.trim());
        return age >= 2 && age <= 18;
    }

    public boolean addSeries(SeriesModel s) {
        if (s == null || s.SeriesId == null || s.SeriesId.isBlank()) return false;
        if (!isValidAgeRestriction(s.SeriesAge)) return false;
        if (!isNumeric(s.SeriesNumberOfEpisodes)) return false;
        if (findSeries(s.SeriesId) != null) return false;
        seriesList.add(s);
        return true;
    }

    public SeriesModel findSeries(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public boolean updateSeries(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel s = findSeries(id);
        if (s == null) return false;

        if (newName != null && !newName.isBlank()) s.SeriesName = newName;
        if (newAge != null && !newAge.isBlank()) {
            if (!isValidAgeRestriction(newAge)) return false;
            s.SeriesAge = newAge;
        }
        if (newEpisodes != null && !newEpisodes.isBlank()) {
            if (!isNumeric(newEpisodes)) return false;
            s.SeriesNumberOfEpisodes = newEpisodes;
        }
        return true;
    }

    public boolean deleteSeries(String id) {
        SeriesModel s = findSeries(id);
        if (s == null) return false;
        return seriesList.remove(s);
    }

    public String generateReport() {
        if (seriesList.isEmpty()) {
            return "No series have been captured.\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n================= SERIES REPORT =================\n");
        sb.append(String.format("%-12s %-25s %-8s %-10s\n", "Series ID", "Series Name", "Age", "Episodes"));
        sb.append("-------------------------------------------------\n");
        for (SeriesModel s : seriesList) {
            sb.append(String.format("%-12s %-25s %-8s %-10s\n",
                    s.SeriesId, s.SeriesName, s.SeriesAge, s.SeriesNumberOfEpisodes));
        }
        sb.append("=================================================\n");
        return sb.toString();
    }

    public void CaptureSeries() {
        System.out.println("\n-- Capture New TV Series --");
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine().trim();
        if (findSeries(id) != null) {
            System.out.println("A series with this ID already exists.");
            return;
        }
        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine().trim();
        String age;
        while (true) {
            System.out.print("Enter Age Restriction (2-18): ");
            age = scanner.nextLine().trim();
            if (!isNumeric(age)) {
                System.out.println("Invalid: must be number.");
                continue;
            }
            if (!isValidAgeRestriction(age)) {
                System.out.println("Invalid: must be between 2 and 18.");
                continue;
            }
            break;
        }
        String episodes;
        while (true) {
            System.out.print("Enter Number of Episodes: ");
            episodes = scanner.nextLine().trim();
            if (!isNumeric(episodes)) {
                System.out.println("Invalid: must be number.");
                continue;
            }
            break;
        }
        SeriesModel s = new SeriesModel(id, name, age, episodes);
        if (addSeries(s)) System.out.println("Series saved.");
        else System.out.println("Failed to save series.");
    }

    public void SearchSeries() {
        System.out.print("Enter Series ID: ");
        SeriesModel s = findSeries(scanner.nextLine().trim());
        if (s == null) System.out.println("No series found.");
        else {
            System.out.println("Series ID: " + s.SeriesId);
            System.out.println("Name: " + s.SeriesName);
            System.out.println("Age: " + s.SeriesAge);
            System.out.println("Episodes: " + s.SeriesNumberOfEpisodes);
        }
    }

    public void UpdateSeries() {
        System.out.print("Enter Series ID to update: ");
        String id = scanner.nextLine().trim();
        SeriesModel s = findSeries(id);
        if (s == null) {
            System.out.println("No series found.");
            return;
        }
        System.out.print("Enter new name (blank keep): ");
        String newName = scanner.nextLine();
        System.out.print("Enter new age (blank keep): ");
        String newAge = scanner.nextLine();
        System.out.print("Enter new episodes (blank keep): ");
        String newEpisodes = scanner.nextLine();
        boolean ok = updateSeries(id, newName, newAge, newEpisodes);
        System.out.println(ok ? "Updated." : "Update failed.");
    }

    public void DeleteSeries() {
        System.out.print("Enter Series ID to delete: ");
        String id = scanner.nextLine().trim();
        SeriesModel s = findSeries(id);
        if (s == null) {
            System.out.println("No series found.");
            return;
        }
        System.out.print("Confirm delete? (Y/N): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
            deleteSeries(id);
            System.out.println("Deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    public void SeriesReport() {
        System.out.println(generateReport());
    }

    public void ExitSeriesApplication() {
        System.out.println("Goodbye!");
    }
}

