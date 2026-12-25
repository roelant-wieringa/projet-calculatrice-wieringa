/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;
import java.util.Scanner;
/**
 *
 * @author Roelant
 */
public class Javacalculatrice {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        System.out.print("Premier nombre : ");
        double a = scanner.nextDouble();

        System.out.print("Opération (+, -, *, /) : ");
        char operation = scanner.next().charAt(0);

        System.out.print("Deuxième nombre : ");
        double b = scanner.nextDouble();

        switch (operation) {
            case '+':
                System.out.println("Résultat : " + (a + b));
                break;
            case '-':
                System.out.println("Résultat : " + (a - b));
                break;
            case '*':
                System.out.println("Résultat : " + (a * b));
                break;
                
                case '/':
                if (b == 0) {
                    System.out.println("Erreur : division par zéro impossible.");
                } else {
                    System.out.println("Résultat : " + (a / b));
                }
                break;
            default:
                System.out.println("Erreur : opération inconnue.");
        }

        scanner.close();
    }
                }
       
   