package com.simulation.epic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EFootballPackSimulator {
    static final int COIN_900 = 900;
    static final int COIN_100 = 100;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ---------- USER INPUT ----------
        System.out.print("Enter total number of players in pack: ");
        int totalPlayers = sc.nextInt();

        System.out.print("Enter number of EPIC players in pack: ");
        int epicCount = sc.nextInt();

        if (epicCount > totalPlayers) {
            System.out.println("Invalid input: Epics cannot exceed total players.");
            return;
        }

        // ---------- CREATE PACK ----------
        List<String> pack = new ArrayList<>();

        for (int i = 1; i <= epicCount; i++) {
            pack.add("EPIC"+i);
        }

        for (int i = 0; i < totalPlayers - epicCount; i++) {
            pack.add("NORMAL");
        }

        int coinsSpent = 0;
        int epicsPulled = 0;

        // ---------- SIMULATION LOOP ----------
        while (!pack.isEmpty()) {

            System.out.println("\nRemaining players in pack: " + pack.size());
            System.out.println("Remaining EPICs: " + countEpics(pack));
            System.out.println("Coins spent so far: " + coinsSpent);

            System.out.println("\nChoose spin option:");
            System.out.println("1 → 900 coins (10 players)");
            System.out.println("2 → 100 coins (1 player)");
            System.out.println("0 → Exit");

            int choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("\nYou exited the pack.");
                break;
            }

            int pullCount;
            int coinCost;

            if (choice == 1) {
                pullCount = 10;
                coinCost = COIN_900;
            } else if (choice == 2) {
                pullCount = 1;
                coinCost = COIN_100;
            } else {
                System.out.println("Invalid choice.");
                continue;
            }

            if (pack.size() < pullCount) {
                pullCount = pack.size(); // last pull if pack smaller
            }

            Collections.shuffle(pack);

            System.out.println("\n--- Pull Result ---");
            for (int i = 0; i < pullCount; i++) {
                String pulled = pack.remove(0);
                System.out.println("Pulled: " + pulled);

                if (pulled.startsWith("EPIC")) {
                    epicsPulled++;
                }
            }

            coinsSpent += coinCost;
        }

        // ---------- FINAL RESULT ----------
        System.out.println("\n===== FINAL SUMMARY =====");
        System.out.println("Total coins spent: " + coinsSpent);
        System.out.println("Total EPICs pulled: " + epicsPulled);
        System.out.println("Pack fully cleared: " + pack.isEmpty());

        sc.close();
    }

    // Utility method to count remaining epics
    static int countEpics(List<String> pack) {
        int count = 0;
        for (String p : pack) {
            if (p.startsWith("EPIC")) {
                count++;
            }
        }
        return count;
    }
}
