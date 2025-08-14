package com.mycompany.progprac;

import java.util.Scanner;

public class App {
    private static void menu() {
        System.out.println("\n1. Capture Series");
        System.out.println("2. Search Series");
        System.out.println("3. Update Series");
        System.out.println("4. Delete Series");
        System.out.println("5. Report");
        System.out.println("6. Exit");
        System.out.print("Choice: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Series series = new Series(sc);
        boolean run = true;
        while (run) {
            menu();
            switch (sc.nextLine().trim()) {
                case "1": series.CaptureSeries(); break;
                case "2": series.SearchSeries(); break;
                case "3": series.UpdateSeries(); break;
                case "4": series.DeleteSeries(); break;
                case "5": series.SeriesReport(); break;
                case "6": series.ExitSeriesApplication(); run = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
