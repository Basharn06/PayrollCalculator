package com.pluralsight;
import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("What is your name? ");
        String name = scanner.nextLine();

        System.out.print("How many hours did you work? ");
        float hours = scanner.nextFloat();

        System.out.print("What is your pay rate? ");
        float pay = scanner.nextFloat();

        float gross;

        if (hours > 40) {
            float reghours = 40;
            float overtime = hours - 40;

            gross = (reghours * pay) + (overtime * pay * 1.5f) ;
        } else {
            gross = hours * pay;
        }


        System.out.println("Hello " + name + "\n Your Total gross pay for this week is $" + gross );












    }
}
