/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bakery_management;

/**
 *
 * @author aaron
 */
import java.util.*;

public class BAkery_management {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        
        System.out.println("Welcome to the bakery shop! Please select from this menu:");
        Menu();
        
        System.out.print("Enter the number corresponding to your choice: ");
        int menudi = sc.nextInt();
        
        Selected(menudi, sc);
        sc.close();
        
    }

    public static void Menu() {
        System.out.println("1. Ensaymada - P15");
        System.out.println("2. Gardenia bread - P60");
        System.out.println("3. Pinoy Tasty - P50");
        System.out.println("4. Spanish bread - P20");
        System.out.println("5. Crinkle - P20");
        
    }

    public static void Selected(int menudi, Scanner sc) {
        int quantity;
        float price = 0;

        switch (menudi) {
            case 1:
                price = 15;
                System.out.print("Enter the quantity: ");
                quantity = sc.nextInt();
                break;
            case 2:
                price = 60;
                System.out.print("Enter the quantity: ");
                quantity = sc.nextInt();
                break;
            case 3:
                price = 50;
                System.out.print("Enter the quantity: ");
                quantity = sc.nextInt();
                break;
            case 4:
                price = 20;
                System.out.print("Enter the quantity: ");
                quantity = sc.nextInt();
                break;
            case 5:
                price = 20;
                System.out.print("Enter the quantity: ");
                quantity = sc.nextInt();
                break;
            default:
                System.out.println("Error: Invalid choice.");
                return;
        }

        float totalCost = price * quantity; 
        System.out.printf("You ordered %d item(s) at P%.2f each. Total cost: P%.2f%n", quantity, price, totalCost);
    }
}