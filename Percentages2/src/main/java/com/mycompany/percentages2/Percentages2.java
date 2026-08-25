/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

/**
 *
 * @author 26015233
 */
import java.util.Scanner;
public class Percentages2 {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.print(" Enter your first double: ");
    double a = input.nextDouble();
    System.out.print(" Enter your second double: ");
    double b = input.nextDouble();
    
    computePercent(a , b);
    computePercent(a , b);
    }
    public static void computePercent( double a , double b){
        double percent = (a/b)*100;
    System.out.println(a + " is " + percent + " percent is " + b + ".");
    }
}
