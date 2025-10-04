package com.pluralsight;

import java.util.Random;

class Dice {
    // generate number from 1-6
    int roll() {
        int minValue = 1;
        int maxValue = 6;
        return (int)(Math.random() * maxValue) + minValue;
    }
}

     public class DiceApp {
     public static void main(String[] args) {
        Dice dice = new Dice();

        int roll1, roll2;
        int count2 = 0, count4 = 0, count6 = 0, count7 = 0;

        for (int i = 1; i <= 100; i++) {
            roll1 = dice.roll();
            roll2 = dice.roll();
            int sum = roll1 + roll2;

            System.out.printf("Roll %3d: %d + %d = %d%n", i, roll1, roll2, sum);

            switch (sum) {
                case 2: count2++; break;
                case 4: count4++; break;
                case 6: count6++; break;
                case 7: count7++; break;
                default:
            }
        }

        System.out.println("\nTotals (by sum):");
        System.out.println("Sum 2: " + count2);
        System.out.println("Sum 4: " + count4);
        System.out.println("Sum 6: " + count6);
        System.out.println("Sum 7: " + count7);
    }
}
