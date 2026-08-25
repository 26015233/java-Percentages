/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 26015233
 */
public class Percentages {

    public static void main(String[] args) {
    double a = 4.0;
    double b = 9.0;
    
    computePercent( a , b);
    computePercent( b , b);
    }
    public static void computePercent(double a , double b){
    double percent = (a/b)*100;
    System.out.println(a + " is " + percent + " percent of " + b + "." );
    }
}
